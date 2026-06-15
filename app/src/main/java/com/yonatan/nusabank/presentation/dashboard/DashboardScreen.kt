package com.yonatan.nusabank.presentation.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Savings
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.yonatan.nusabank.core.common.MoneyFormatter
import com.yonatan.nusabank.domain.model.account.DebitCard
import com.yonatan.nusabank.domain.model.account.ScheduledTransfer
import com.yonatan.nusabank.domain.model.account.SmartNotification
import com.yonatan.nusabank.domain.model.account.SpendingCategory
import com.yonatan.nusabank.domain.model.transaction.TransactionType
import com.yonatan.nusabank.presentation.components.ActionTile
import com.yonatan.nusabank.presentation.components.GradientPanel
import com.yonatan.nusabank.presentation.components.HeroCard
import com.yonatan.nusabank.presentation.components.NusaTopAppBar
import com.yonatan.nusabank.presentation.components.SectionTitle
import com.yonatan.nusabank.presentation.components.SoftCard
import com.yonatan.nusabank.presentation.components.StatusPill
import com.yonatan.nusabank.presentation.theme.BankBlue
import com.yonatan.nusabank.presentation.theme.BankCream
import com.yonatan.nusabank.presentation.theme.BankGold
import com.yonatan.nusabank.presentation.theme.BankGreen
import com.yonatan.nusabank.presentation.theme.BankGreenSoft
import com.yonatan.nusabank.presentation.theme.Negative
import com.yonatan.nusabank.presentation.theme.Positive

@Composable
fun DashboardScreen(
    state: DashboardUiState,
    onTransfer: () -> Unit,
    onToggleBalance: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BankCream)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            NusaTopAppBar(
                title = "NusaBank Priority",
                subtitle = "Secure banking command center"
            )
        }

        item {
            Column {
                Text(
                    "Good evening, ${state.profile?.fullName?.substringBefore(" ") ?: "Yonatan"}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = BankBlue
                )
                Text(state.profile?.segment ?: "Your money, cards, transfers, and security are ready", color = Color.DarkGray)
            }
        }

        item {
            val account = state.selectedAccount
            HeroCard(
                title = account?.productName ?: "Nusa Priority Account",
                subtitle = account?.accountNumber ?: "8840 1102 9981",
                amount = MoneyFormatter.rupiah(account?.availableBalance ?: 0L),
                hidden = !state.balanceVisible,
                onToggle = onToggleBalance
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.accounts) { account ->
                    AccountSelectorCard(
                        name = account.productName,
                        number = account.accountNumber,
                        amount = MoneyFormatter.rupiah(account.availableBalance),
                        selected = account.accountNumber == state.selectedAccount?.accountNumber
                    )
                }
            }
        }

        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionTile("Transfer", "PIN secured", Icons.Rounded.Send, Modifier.weight(1f), onTransfer)
                ActionTile("QR Pay", "Fast checkout", Icons.Rounded.QrCodeScanner, Modifier.weight(1f)) {}
                ActionTile("Cards", "Freeze limit", Icons.Rounded.CreditCard, Modifier.weight(1f)) {}
            }
        }

        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionTile("Bills", "Reminder", Icons.Rounded.Payments, Modifier.weight(1f)) {}
                ActionTile("Vault", "Goals", Icons.Rounded.Savings, Modifier.weight(1f)) {}
                ActionTile("More", "Services", Icons.Rounded.GridView, Modifier.weight(1f)) {}
            }
        }

        item { SectionTitle("Financial Intelligence", "Live") }

        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MoneyMetricCard("Income", MoneyFormatter.rupiah(state.monthlyIncome), "June inflow", Positive, Modifier.weight(1f))
                MoneyMetricCard("Expense", MoneyFormatter.rupiah(state.monthlyExpense), "June outflow", Negative, Modifier.weight(1f))
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.insights) { insight ->
                    InsightCard(insight)
                }
            }
        }

        item { SecurityCenterCard(state) }

        if (state.cards.isNotEmpty()) {
            item { SectionTitle("Cards Command", "Live limit") }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(state.cards) { card -> CardCommandCard(card) }
                }
            }
        }

        if (state.spendingCategories.isNotEmpty()) {
            item { SectionTitle("Spending Radar", "This month") }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(state.spendingCategories) { item -> SpendingRadarCard(item) }
                }
            }
        }

        if (state.scheduledTransfers.isNotEmpty()) {
            item { SectionTitle("Scheduled Transfers", "Guarded") }
            items(state.scheduledTransfers.take(3)) { schedule -> ScheduledTransferRow(schedule) }
        }

        if (state.notifications.isNotEmpty()) {
            item { SectionTitle("Smart Notifications", "Priority") }
            items(state.notifications.take(3)) { notification -> NotificationRow(notification) }
        }

        item { SectionTitle("Recent Activity", "View all") }

        items(state.transactions.take(5)) { tx ->
            TransactionRow(tx.title, tx.description, tx.transactionDate, tx.amount, tx.type)
        }

        item { SectionTitle("Smart Banking Services") }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.services) { service ->
                    ServiceCapsule(service.name, service.caption)
                }
            }
        }
    }
}

@Composable
private fun AccountSelectorCard(name: String, number: String, amount: String, selected: Boolean) {
    SoftCard(
        modifier = Modifier
            .width(252.dp)
            .background(Color.Transparent)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(if (selected) BankGreen else BankBlue.copy(alpha = .10f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.AccountBalanceWallet, contentDescription = null, tint = if (selected) Color.White else BankBlue) }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(name, color = BankBlue, fontWeight = FontWeight.ExtraBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(number, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
        }
        Text(amount, color = BankGreen, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun MoneyMetricCard(title: String, amount: String, caption: String, tone: Color, modifier: Modifier) {
    SoftCard(modifier = modifier) {
        Text(title, color = Color.Gray, fontWeight = FontWeight.SemiBold)
        Text(amount, color = tone, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleMedium, maxLines = 1)
        Text(caption, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun InsightCard(insight: MoneyInsight) {
    SoftCard(modifier = Modifier.width(178.dp)) {
        Icon(Icons.Rounded.Insights, contentDescription = null, tint = BankGold)
        Text(insight.title, color = BankBlue, fontWeight = FontWeight.ExtraBold)
        Text(insight.value, color = BankGreen, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleLarge)
        Text(insight.caption, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun SecurityCenterCard(state: DashboardUiState) {
    GradientPanel {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color.White.copy(alpha = .18f), RoundedCornerShape(18.dp)),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Rounded.Security, contentDescription = null, tint = BankGold) }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("Security Center", color = Color.White, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleLarge)
                    Text("Device binding, session guard, risk monitor", color = Color.White.copy(alpha = .78f))
                }
                StatusPill("${state.securityScore}%", BankGold)
            }
            state.smartAlerts.forEach { alert ->
                val tone = when (alert.level) {
                    AlertLevel.SAFE -> Positive
                    AlertLevel.INFO -> BankGold
                    AlertLevel.WARNING -> BankCream
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(10.dp).background(tone, RoundedCornerShape(10.dp)))
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text(alert.title, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text(alert.description, color = Color.White.copy(alpha = .72f), style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun TransactionRow(title: String, description: String, date: String, amount: Long, type: TransactionType) {
    SoftCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .background(BankGold.copy(alpha = .18f), RoundedCornerShape(18.dp))
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.ReceiptLong, contentDescription = null, tint = BankGreen)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.ExtraBold, color = BankBlue)
                Text(description, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(date, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
            val color = if (type == TransactionType.CREDIT) Positive else Negative
            val sign = if (type == TransactionType.CREDIT) "+" else "-"
            Text("$sign ${MoneyFormatter.rupiah(amount)}", color = color, fontWeight = FontWeight.ExtraBold)
        }
    }
}


@Composable
private fun CardCommandCard(card: DebitCard) {
    SoftCard(modifier = Modifier.width(244.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(BankBlue.copy(alpha = .10f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.CreditCard, contentDescription = null, tint = BankBlue) }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(card.cardName, color = BankBlue, fontWeight = FontWeight.ExtraBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(card.cardNumberMask, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
            StatusPill(card.status, BankGreen)
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Column(Modifier.weight(1f)) {
                Text("Daily Limit", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                Text(MoneyFormatter.rupiah(card.dailyLimit), color = BankBlue, fontWeight = FontWeight.Bold, maxLines = 1)
            }
            Column(Modifier.weight(1f)) {
                Text("Spend", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                Text(MoneyFormatter.rupiah(card.monthlySpend), color = BankGreen, fontWeight = FontWeight.Bold, maxLines = 1)
            }
        }
    }
}

@Composable
private fun SpendingRadarCard(item: SpendingCategory) {
    SoftCard(modifier = Modifier.width(188.dp)) {
        Text(item.category, color = BankBlue, fontWeight = FontWeight.ExtraBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(MoneyFormatter.rupiah(item.amount), color = BankGreen, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleMedium)
        Text("${item.percentage}% of tracked outflow", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .background(BankBlue.copy(alpha = .08f), RoundedCornerShape(12.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(item.percentage.coerceIn(0, 100) / 100f)
                    .height(8.dp)
                    .background(BankGold, RoundedCornerShape(12.dp))
            )
        }
    }
}

@Composable
private fun ScheduledTransferRow(schedule: ScheduledTransfer) {
    SoftCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .background(BankGreen.copy(alpha = .14f), RoundedCornerShape(18.dp))
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.CalendarMonth, contentDescription = null, tint = BankGreen) }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(schedule.destinationAccountName, fontWeight = FontWeight.ExtraBold, color = BankBlue, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("${schedule.frequency} • ${schedule.bankCode} • ${schedule.status}", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                Text(schedule.nextRunAt, color = Color.Gray, style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Text(MoneyFormatter.rupiah(schedule.amount), color = BankGreen, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun NotificationRow(notification: SmartNotification) {
    SoftCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .background(BankGold.copy(alpha = .18f), RoundedCornerShape(18.dp))
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.NotificationsActive, contentDescription = null, tint = BankGold) }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(notification.title, fontWeight = FontWeight.ExtraBold, color = BankBlue)
                Text(notification.description, color = Color.Gray, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            StatusPill(notification.priority, if (notification.priority == "HIGH") Negative else BankGreen)
        }
    }
}

@Composable
private fun ServiceCapsule(name: String, caption: String) {
    SoftCard(modifier = Modifier.width(158.dp).clickable { }) {
        Text(name, color = BankBlue, fontWeight = FontWeight.ExtraBold)
        Text(caption, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
        Text("Open", color = BankGreenSoft, fontWeight = FontWeight.SemiBold)
    }
}
