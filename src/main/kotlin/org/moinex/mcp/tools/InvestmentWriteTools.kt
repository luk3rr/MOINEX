/*
 * Filename: InvestmentWriteTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.common.extension.isHeldInReais
import org.moinex.model.dto.WalletTransactionContextDTO
import org.moinex.model.enums.AssetType
import org.moinex.model.enums.BondType
import org.moinex.model.enums.InterestIndex
import org.moinex.model.enums.InterestType
import org.moinex.model.enums.OperationType
import org.moinex.model.investment.Bond
import org.moinex.model.investment.BondOperation
import org.moinex.model.investment.CryptoExchange
import org.moinex.model.investment.Dividend
import org.moinex.model.investment.Ticker
import org.moinex.model.investment.TickerPurchase
import org.moinex.model.investment.TickerSale
import org.moinex.service.investment.BondInterestCalculationService
import org.moinex.service.investment.BondService
import org.moinex.service.investment.InvestmentTargetService
import org.moinex.service.investment.TickerService
import org.springframework.stereotype.Component
import java.math.BigDecimal

/** Changes to tickers, their operations, fixed income and the allocation targets. */
@Component
class InvestmentWriteTools(
    private val tickerService: TickerService,
    private val bondService: BondService,
    private val bondInterestCalculationService: BondInterestCalculationService,
    private val investmentTargetService: InvestmentTargetService,
    private val support: McpWriteSupport,
) : McpToolProvider {
    override fun tools() =
        tickerTools() + purchaseAndSaleTools() + dividendTools() + exchangeTools() + bondTools() +
            bondOperationTools() + targetTools()

    private fun tickerTools() =
        listOf(
            McpTool(
                name = "create_ticker",
                description =
                    "Adds a stock, fund, REIT, ETF or cryptocurrency. quantity and averagePrice describe a position " +
                        "already held and come together; to record a purchase use create_ticker_purchase instead.",
                inputSchema = schema { ticker(required = true) },
                writes = true,
                covers = listOf("TickerService.createTicker"),
            ) { args ->
                require(args.has("quantity") == args.has("averagePrice")) {
                    "quantity and averagePrice must be given together"
                }
                val ticker =
                    Ticker(
                        createdAt = support.now(),
                        lastUpdate = support.now(),
                        name = args.requiredString("name"),
                        symbol = args.requiredString("symbol"),
                        type = args.requiredEnum<AssetType>("type"),
                        currentQuantity = args.decimal("quantity") ?: BigDecimal.ZERO,
                        currentUnitValue = args.requiredDecimal("currentPrice"),
                        averageUnitValue = args.decimal("averagePrice") ?: BigDecimal.ZERO,
                    )
                written(tickerService.createTicker(ticker))
            },
            McpTool(
                name = "update_ticker",
                description =
                    "Changes a ticker, including a correction of the quantity held or the average price. Only the " +
                        "given fields change.",
                inputSchema =
                    schema {
                        integer("tickerId", "Ticker to change.", required = true)
                        ticker(required = false)
                    },
                writes = true,
                destructive = true,
                covers = listOf("TickerService.updateTicker"),
            ) { args ->
                val current = support.required<Ticker>(args, "tickerId")
                val updated =
                    Ticker(
                        id = current.id,
                        lastUpdate = current.lastUpdate,
                        createdAt = current.createdAt,
                        isArchived = current.isArchived,
                        domain = current.domain,
                        metadata = current.metadata,
                        name = args.string("name") ?: current.name,
                        symbol = args.string("symbol") ?: current.symbol,
                        type = args.enum<AssetType>("type") ?: current.type,
                        currentQuantity = args.decimal("quantity") ?: current.currentQuantity,
                        currentUnitValue = args.decimal("currentPrice") ?: current.currentUnitValue,
                        averageUnitValue = args.decimal("averagePrice") ?: current.averageUnitValue,
                    )
                tickerService.updateTicker(updated)
                written(updated.id)
            },
            byId(
                "unarchive_ticker",
                "Brings an archived ticker back.",
                "tickerId",
                "TickerService.unarchiveTicker",
            ) { tickerService.unarchiveTicker(it) },
            byId(
                "delete_ticker",
                "Deletes a ticker that has no operations.",
                "tickerId",
                "TickerService.deleteTicker",
                destructive = true,
            ) { tickerService.deleteTicker(it) },
        )

    private fun purchaseAndSaleTools() =
        listOf(
            McpTool(
                name = "create_ticker_purchase",
                description = "Records a purchase of a ticker, paid from a wallet.",
                inputSchema =
                    schema {
                        integer("tickerId", "Ticker bought.", required = true)
                        trade(required = true)
                        walletMovement(required = true)
                    },
                writes = true,
                covers = listOf("TickerService.createTickerPurchase"),
            ) { args ->
                val purchase =
                    TickerPurchase(
                        ticker = support.required(args, "tickerId"),
                        quantity = args.requiredDecimal("quantity"),
                        unitPrice = args.requiredDecimal("unitPrice"),
                    )
                tickerService.createTickerPurchase(purchase, support.movement(args))
                written(purchase.id)
            },
            McpTool(
                name = "update_ticker_purchase",
                description = "Changes a purchase. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("purchaseId", "Purchase to change.", required = true)
                        trade(required = false)
                        walletMovement(required = false)
                    },
                writes = true,
                covers = listOf("TickerService.updateTickerPurchase"),
            ) { args ->
                val current = support.required<TickerPurchase>(args, "purchaseId")
                val updated =
                    TickerPurchase(
                        id = current.id,
                        ticker = current.ticker,
                        quantity = args.decimal("quantity") ?: current.quantity,
                        unitPrice = args.decimal("unitPrice") ?: current.unitPrice,
                        walletTransaction = support.movement(args, current.walletTransaction!!),
                    )
                tickerService.updateTickerPurchase(updated)
                written(updated.id)
            },
            byId(
                "delete_ticker_purchase",
                "Deletes a purchase and its wallet transaction.",
                "purchaseId",
                "TickerService.deleteTickerPurchase",
                destructive = true,
            ) { tickerService.deleteTickerPurchase(it) },
            McpTool(
                name = "create_ticker_sale",
                description = "Records a sale of a ticker, received in a wallet.",
                inputSchema =
                    schema {
                        integer("tickerId", "Ticker sold.", required = true)
                        trade(required = true)
                        walletMovement(required = true)
                    },
                writes = true,
                covers = listOf("TickerService.createTickerSale"),
            ) { args ->
                val ticker = support.required<Ticker>(args, "tickerId")
                val sale =
                    TickerSale(
                        ticker = ticker,
                        averageCost = ticker.averageUnitValue,
                        quantity = args.requiredDecimal("quantity"),
                        unitPrice = args.requiredDecimal("unitPrice"),
                    )
                tickerService.createTickerSale(sale, support.movement(args))
                written(sale.id)
            },
            McpTool(
                name = "update_ticker_sale",
                description = "Changes a sale. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("saleId", "Sale to change.", required = true)
                        trade(required = false)
                        walletMovement(required = false)
                    },
                writes = true,
                covers = listOf("TickerService.updateSale"),
            ) { args ->
                val current = support.required<TickerSale>(args, "saleId")
                val updated =
                    TickerSale(
                        id = current.id,
                        ticker = current.ticker,
                        averageCost = current.averageCost,
                        quantity = args.decimal("quantity") ?: current.quantity,
                        unitPrice = args.decimal("unitPrice") ?: current.unitPrice,
                        walletTransaction = support.movement(args, current.walletTransaction!!),
                    )
                tickerService.updateSale(updated)
                written(updated.id)
            },
            byId(
                "delete_ticker_sale",
                "Deletes a sale and its wallet transaction.",
                "saleId",
                "TickerService.deleteTickerSale",
                destructive = true,
            ) { tickerService.deleteTickerSale(it) },
        )

    private fun dividendTools() =
        listOf(
            McpTool(
                name = "create_dividend",
                description = "Records a dividend received from a ticker.",
                inputSchema =
                    schema {
                        integer("tickerId", "Ticker that paid.", required = true)
                        decimal("amount", "Amount received.", required = true)
                        walletMovement(required = true)
                    },
                writes = true,
                covers = listOf("TickerService.createDividend"),
            ) { args ->
                val dividend = Dividend(ticker = support.required(args, "tickerId"))
                tickerService.createDividend(dividend, args.requiredDecimal("amount"), support.movement(args))
                written(dividend.id)
            },
            McpTool(
                name = "update_dividend",
                description = "Changes a dividend. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("dividendId", "Dividend to change.", required = true)
                        integer("tickerId", "Ticker that paid.")
                        decimal("amount", "Amount received.")
                        walletMovement(required = false)
                    },
                writes = true,
                covers = listOf("TickerService.updateDividend"),
            ) { args ->
                val current = support.required<Dividend>(args, "dividendId")
                val movement = support.movement(args, current.walletTransaction!!)
                args.decimal("amount")?.let {
                    require(it.signum() > 0) { "Amount must be greater than zero" }
                    movement.amount = it
                }
                val updated =
                    Dividend(
                        id = current.id,
                        ticker = support.optional(args, "tickerId", current.ticker),
                        walletTransaction = movement,
                    )
                tickerService.updateDividend(updated)
                written(updated.id)
            },
            byId(
                "delete_dividend",
                "Deletes a dividend and its wallet transaction.",
                "dividendId",
                "TickerService.deleteDividend",
                destructive = true,
            ) { tickerService.deleteDividend(it) },
        )

    private fun exchangeTools() =
        listOf(
            McpTool(
                name = "create_crypto_exchange",
                description = "Records the exchange of one cryptocurrency for another.",
                inputSchema = schema { exchange(required = true) },
                writes = true,
                covers = listOf("TickerService.createCryptoExchange"),
            ) { args ->
                val exchange =
                    CryptoExchange(
                        soldCrypto = support.required(args, "soldTickerId"),
                        receivedCrypto = support.required(args, "receivedTickerId"),
                        soldQuantity = args.requiredDecimal("soldQuantity"),
                        receivedQuantity = args.requiredDecimal("receivedQuantity"),
                        date = support.dateTime(args),
                        description = args.string("description").orEmpty(),
                    )
                tickerService.createCryptoExchange(exchange)
                written(exchange.id)
            },
            McpTool(
                name = "update_crypto_exchange",
                description = "Changes a cryptocurrency exchange. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("exchangeId", "Exchange to change.", required = true)
                        exchange(required = false)
                    },
                writes = true,
                covers = listOf("TickerService.updateCryptoExchange"),
            ) { args ->
                val current = support.required<CryptoExchange>(args, "exchangeId")
                val updated =
                    CryptoExchange(
                        id = current.id,
                        soldCrypto = support.optional(args, "soldTickerId", current.soldCrypto),
                        receivedCrypto = support.optional(args, "receivedTickerId", current.receivedCrypto),
                        soldQuantity = args.decimal("soldQuantity") ?: current.soldQuantity,
                        receivedQuantity = args.decimal("receivedQuantity") ?: current.receivedQuantity,
                        date = support.dateTime(args, current.date),
                        description = args.text("description", current.description).orEmpty(),
                    )
                tickerService.updateCryptoExchange(updated)
                written(updated.id)
            },
            byId(
                "delete_crypto_exchange",
                "Deletes a cryptocurrency exchange and reverts the quantities.",
                "exchangeId",
                "TickerService.deleteCryptoExchange",
                destructive = true,
            ) { tickerService.deleteCryptoExchange(it) },
        )

    private fun bondTools() =
        listOf(
            McpTool(
                name = "create_bond",
                description = "Adds a fixed income security. Its value comes from the operations recorded on it.",
                inputSchema = schema { bond(required = true) },
                writes = true,
                covers = listOf("BondService.createBond"),
            ) { args ->
                val bond =
                    Bond(
                        name = args.requiredString("name"),
                        symbol = args.string("symbol")?.takeIf { it.isNotBlank() },
                        type = args.requiredEnum<BondType>("type"),
                        issuer = args.string("issuer")?.takeIf { it.isNotBlank() },
                        maturityDate = args.date("maturityDate"),
                        interestType = args.enum<InterestType>("interestType"),
                        interestIndex = args.enum<InterestIndex>("interestIndex"),
                        interestRate = args.decimal("interestRate"),
                    )
                bondService.createBond(bond)
                written(bond.id)
            },
            McpTool(
                name = "update_bond",
                description = "Changes a fixed income security. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("bondId", "Bond to change.", required = true)
                        bond(required = false)
                    },
                writes = true,
                covers = listOf("BondService.updateBond"),
            ) { args ->
                val current = support.required<Bond>(args, "bondId")
                val updated =
                    Bond(
                        id = current.id,
                        name = args.string("name") ?: current.name,
                        symbol = args.text("symbol", current.symbol),
                        type = args.enum<BondType>("type") ?: current.type,
                        issuer = args.text("issuer", current.issuer),
                        maturityDate = args.date("maturityDate") ?: current.maturityDate,
                        interestType = args.enum<InterestType>("interestType") ?: current.interestType,
                        interestIndex = args.enum<InterestIndex>("interestIndex") ?: current.interestIndex,
                        interestRate = args.decimal("interestRate") ?: current.interestRate,
                        archived = current.archived,
                    )
                bondService.updateBond(updated)
                written(updated.id)
            },
            byId("archive_bond", "Archives a bond.", "bondId", "BondService.archiveBond") {
                bondService.archiveBond(it)
            },
            byId("unarchive_bond", "Brings an archived bond back.", "bondId", "BondService.unarchiveBond") {
                bondService.unarchiveBond(it)
            },
            byId(
                "delete_bond",
                "Deletes a bond that has no operations.",
                "bondId",
                "BondService.deleteBond",
                destructive = true,
            ) { bondService.deleteBond(it) },
            McpTool(
                name = "set_bond_monthly_interest",
                description = "Replaces the calculated interest of one month of a bond with the given value.",
                inputSchema =
                    schema {
                        integer("bondId", "Bond.", required = true)
                        month("month", "Month to adjust.", required = true)
                        decimal("interest", "Interest of that month.", required = true)
                    },
                writes = true,
                covers = listOf("BondInterestCalculationService.adjustMonthlyInterest"),
            ) { args ->
                val id = args.requiredInt("bondId")
                bondInterestCalculationService.adjustMonthlyInterest(
                    id,
                    args.requiredMonth("month"),
                    args.requiredDecimal("interest"),
                )
                written(id)
            },
            McpTool(
                name = "reset_bond_monthly_interest",
                description = "Goes back to the calculated interest for a month that was adjusted by hand.",
                inputSchema =
                    schema {
                        integer("bondId", "Bond.", required = true)
                        month("month", "Month to reset.", required = true)
                    },
                writes = true,
                destructive = true,
                covers = listOf("BondInterestCalculationService.resetToAutomaticCalculation"),
            ) { args ->
                val id = args.requiredInt("bondId")
                bondInterestCalculationService.resetToAutomaticCalculation(id, args.requiredMonth("month"))
                written(id)
            },
        )

    private fun bondOperationTools() =
        listOf(
            McpTool(
                name = "create_bond_operation",
                description =
                    "Records a purchase (BUY) or redemption (SELL) of a bond. For CDB, LCI and LCA with units of 1, " +
                        "quantity is the principal in reais. On a SELL, taxes and netProfit default to the app's " +
                        "estimate, computed from interest.",
                inputSchema =
                    schema {
                        integer("bondId", "Bond.", required = true)
                        enum<OperationType>("operationType", "BUY or SELL.", required = true)
                        bondTrade(required = true)
                        walletMovement(required = true)
                    },
                writes = true,
                covers =
                    listOf(
                        "BondService.createBondOperation",
                        "BondService.estimateRedemption",
                        "BondService.redemptionNetProfit",
                    ),
            ) { args ->
                val bond = support.required<Bond>(args, "bondId")
                val type = args.requiredEnum<OperationType>("operationType")
                val quantity = args.requiredDecimal("quantity")
                val unitPrice = args.requiredDecimal("unitPrice")
                val fees = args.decimal("fees") ?: BigDecimal.ZERO
                val movement = support.movement(args)
                var taxes = args.decimal("taxes") ?: BigDecimal.ZERO
                var netProfit = args.decimal("netProfit") ?: BigDecimal.ZERO

                if (type == OperationType.SELL && !args.has("netProfit")) {
                    val estimate =
                        bondService.estimateRedemption(bond, quantity, unitPrice, movement.date.toLocalDate())
                    val interest = args.decimal("interest") ?: estimate.interestShare
                    if (!args.has("taxes") && estimate.taxApplicable) taxes = estimate.estimatedTax
                    netProfit = bondService.redemptionNetProfit(bond, quantity, unitPrice, interest, fees, taxes)
                }

                val operation =
                    BondOperation(
                        bond = bond,
                        operationType = type,
                        quantity = quantity,
                        unitPrice = unitPrice,
                        fees = fees,
                        taxes = taxes,
                        netProfit = netProfit,
                    )
                bondService.createBondOperation(operation, movement)
                mapOf(
                    "id" to operation.id,
                    "heldInReais" to bond.isHeldInReais(),
                    "taxes" to taxes,
                    "netProfit" to netProfit,
                )
            },
            McpTool(
                name = "update_bond_operation",
                description = "Changes a bond operation. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("operationId", "Operation to change.", required = true)
                        bondTrade(required = false)
                        walletMovement(required = false)
                    },
                writes = true,
                covers = listOf("BondService.updateBondOperation"),
            ) { args ->
                require(!args.has("interest")) { "interest is only used when creating a redemption" }
                val current = support.required<BondOperation>(args, "operationId")
                val updated =
                    BondOperation(
                        id = current.id,
                        bond = current.bond,
                        operationType = current.operationType,
                        quantity = args.decimal("quantity") ?: current.quantity,
                        unitPrice = args.decimal("unitPrice") ?: current.unitPrice,
                        fees = args.decimal("fees") ?: current.fees,
                        taxes = args.decimal("taxes") ?: current.taxes,
                        netProfit = args.decimal("netProfit") ?: current.netProfit,
                        spread = current.spread,
                        walletTransaction = current.walletTransaction,
                    )
                val movement = support.movement(args, current.walletTransaction!!)
                bondService.updateBondOperation(
                    updated,
                    WalletTransactionContextDTO(
                        wallet = movement.wallet,
                        date = movement.date,
                        category = movement.category,
                        description = movement.description,
                        status = movement.status,
                        includeInAnalysis = movement.includeInAnalysis,
                    ),
                )
                written(updated.id)
            },
            byId(
                "delete_bond_operation",
                "Deletes a bond operation and its wallet transaction.",
                "operationId",
                "BondService.deleteBondOperation",
                destructive = true,
            ) { bondService.deleteBondOperation(it) },
        )

    private fun targetTools() =
        listOf(
            McpTool(
                name = "set_investment_targets",
                description = "Sets the target share of each asset type. The percentages must add up to 100.",
                inputSchema =
                    schema {
                        objects("targets", "One entry per asset type.", required = true) {
                            enum<AssetType>("assetType", "Asset type.", required = true)
                            decimal("percentage", "Share from 0 to 100.", required = true)
                        }
                    },
                writes = true,
                covers = listOf("InvestmentTargetService.saveTargets"),
            ) { args ->
                val targets =
                    args.objects("targets").orEmpty().associate {
                        it.requiredEnum<AssetType>("assetType") to it.requiredDecimal("percentage")
                    }
                require(targets.isNotEmpty()) { "targets is required" }
                investmentTargetService.saveTargets(targets)
                mapOf("targets" to targets.mapKeys { it.key.name })
            },
        )

    private fun SchemaBuilder.ticker(required: Boolean) {
        string("name", "Name.", required)
        string("symbol", "Unique symbol as on Yahoo Finance, e.g. ABCD3.SA.", required)
        enum<AssetType>("type", "Asset type. Fixed income uses create_bond.", required)
        decimal("currentPrice", "Current unit price in BRL.", required)
        decimal("quantity", "Quantity held.")
        decimal("averagePrice", "Average unit price paid.")
    }

    private fun SchemaBuilder.trade(required: Boolean) {
        decimal("quantity", "Number of units.", required)
        decimal("unitPrice", "Price of each unit.", required)
    }

    private fun SchemaBuilder.bondTrade(required: Boolean) {
        decimal("quantity", "Number of units, or principal in reais.", required)
        decimal("unitPrice", "Price of each unit, 1 when the quantity is in reais.", required)
        decimal("fees", "Fees, default 0.")
        decimal("taxes", "Taxes.")
        decimal("netProfit", "Profit of a redemption, after fees and taxes; added to the amount received.")
        decimal("interest", "Interest taken out by a redemption, default the app's estimate.")
    }

    private fun SchemaBuilder.exchange(required: Boolean) {
        integer("soldTickerId", "Cryptocurrency given.", required)
        integer("receivedTickerId", "Cryptocurrency received.", required)
        decimal("soldQuantity", "Quantity given.", required)
        decimal("receivedQuantity", "Quantity received.", required)
        date("date", "Date, default today.")
        string("description", "Free text.")
    }

    private fun SchemaBuilder.bond(required: Boolean) {
        string("name", "Unique name.", required)
        enum<BondType>("type", "Kind of security.", required)
        string("symbol", "Code of the security.")
        string("issuer", "Who issued it.")
        date("maturityDate", "When it matures.")
        enum<InterestType>("interestType", "How it pays interest.")
        enum<InterestIndex>("interestIndex", "Index it follows.")
        decimal("interestRate", "Rate in percent, e.g. \"110\" for 110% of CDI.")
    }
}
