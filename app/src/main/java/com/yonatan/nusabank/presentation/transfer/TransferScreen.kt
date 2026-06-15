package com.yonatan.nusabank.presentation.transfer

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CreditScore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.yonatan.nusabank.core.common.MoneyFormatter
import com.yonatan.nusabank.domain.model.transfer.Beneficiary
import com.yonatan.nusabank.domain.model.policy.TransferRiskLevel
import com.yonatan.nusabank.presentation.components.BrandChip
import com.yonatan.nusabank.presentation.components.GradientPanel
import com.yonatan.nusabank.presentation.components.NusaInput
import com.yonatan.nusabank.presentation.components.NusaPrimaryButton
import com.yonatan.nusabank.presentation.components.NusaSecondaryButton
import com.yonatan.nusabank.presentation.components.NusaTopAppBar
import com.yonatan.nusabank.presentation.components.SectionTitle
import com.yonatan.nusabank.presentation.components.SoftCard
import com.yonatan.nusabank.presentation.components.StatusPill
import com.yonatan.nusabank.presentation.theme.BankBlue
import com.yonatan.nusabank.presentation.theme.BankCream
import com.yonatan.nusabank.presentation.theme.BankGold
import com.yonatan.nusabank.presentation.theme.BankGreen
import com.yonatan.nusabank.presentation.theme.Negative
import com.yonatan.nusabank.presentation.theme.Positive

@Composable
fun TransferScreen(
    state: TransferUiState,
    onDestination: (String) -> Unit,
    onAmount: (String) -> Unit,
    onRemark: (String) -> Unit,
    onPin: (String) -> Unit,
    onInquiry: () -> Unit,
    onProceedToPin: () -> Unit,
    onExecute: () -> Unit,
    onBackHome: () -> Unit,
    onBackToForm: () -> Unit,
    onBeneficiary: (Beneficiary) -> Unit,
    onTransferMode: (TransferMode) -> Unit,
    onScheduleDate: (String) -> Unit,
    onToggleSaveBeneficiary: () -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(BankCream)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        NusaTopAppBar(
            title = "NusaBank Transfer",
            subtitle = "Inquiry, risk check, PIN authorization"
        )

        TransferHeader(state)

        StepTimeline(state.step)

        when (state.step) {
            TransferStep.FORM -> TransferForm(
                state = state,
                onDestination = onDestination,
                onAmount = onAmount,
                onRemark = onRemark,
                onBeneficiary = onBeneficiary,
                onTransferMode = onTransferMode,
                onScheduleDate = onScheduleDate,
                onToggleSaveBeneficiary = onToggleSaveBeneficiary,
                onInquiry = onInquiry
            )

            TransferStep.CONFIRMATION -> ConfirmationView(
                state = state,
                onProceedToPin = onProceedToPin,
                onEdit = onBackToForm
            )

            TransferStep.PIN -> PinAuthorizationView(
                state = state,
                onPin = onPin,
                onExecute = onExecute
            )

            TransferStep.RECEIPT -> ReceiptView(
                state = state,
                onBackHome = onBackHome
            )
        }
    }
}

@Composable
private fun TransferHeader(state: TransferUiState) {
    GradientPanel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .background(Color.White.copy(alpha = .16f), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.Security, contentDescription = null, tint = BankGold) }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("Smart Transfer Guard", color = Color.White, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleLarge)
                Text("Daily limit, beneficiary trust, schedule mode, and transaction risk are checked before PIN", color = Color.White.copy(alpha = .76f))
            }
        }
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatusPill(state.riskLevel.label, riskTone(state.riskLevel))
            StatusPill("Trust ${state.policyDecision?.trustScore ?: 100}%", BankGold)
            StatusPill("After limit ${MoneyFormatter.rupiah(state.policyDecision?.remainingLimitAfterTransfer ?: (state.dailyLimit - state.usedLimit))}", BankGreen)
        }
    }
}

@Composable
private fun StepTimeline(step: TransferStep) {
    val items = listOf(
        TransferStep.FORM to "Details",
        TransferStep.CONFIRMATION to "Review",
        TransferStep.PIN to "PIN",
        TransferStep.RECEIPT to "Receipt"
    )
    SoftCard {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            items.forEach { (itemStep, label) ->
                val active = items.indexOfFirst { it.first == step } >= items.indexOfFirst { it.first == itemStep }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(if (active) BankGreen else BankGreen.copy(alpha = .12f), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) { Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = if (active) Color.White else BankGreen, modifier = Modifier.size(18.dp)) }
                    Spacer(Modifier.height(6.dp))
                    Text(label, color = if (active) BankBlue else Color.Gray, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun TransferForm(
    state: TransferUiState,
    onDestination: (String) -> Unit,
    onAmount: (String) -> Unit,
    onRemark: (String) -> Unit,
    onBeneficiary: (Beneficiary) -> Unit,
    onTransferMode: (TransferMode) -> Unit,
    onScheduleDate: (String) -> Unit,
    onToggleSaveBeneficiary: () -> Unit,
    onInquiry: () -> Unit
) {
    SectionTitle("Favorite Beneficiaries")
    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(state.beneficiaries) { beneficiary ->
            BeneficiaryCard(
                beneficiary = beneficiary,
                selected = state.selectedBeneficiary?.id == beneficiary.id,
                onClick = { onBeneficiary(beneficiary) }
            )
        }
    }

    SoftCard {
        Text("Transfer details", fontWeight = FontWeight.ExtraBold, color = BankBlue, style = MaterialTheme.typography.titleLarge)
        InfoBanner(Icons.Rounded.AccountBalance, "Source account", state.sourceAccountNumber)
        NusaInput(state.destinationAccountNumber, "Destination account", onValueChange = onDestination)
        NusaInput(state.amount, "Amount", onValueChange = onAmount)
        NusaInput(state.remark, "Remark", onValueChange = onRemark)
    }

    SoftCard {
        Text("Transfer mode", fontWeight = FontWeight.ExtraBold, color = BankBlue, style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            TransferMode.entries.forEach { mode ->
                BrandChip(
                    text = mode.label,
                    selected = state.transferMode == mode,
                    modifier = Modifier.weight(1f),
                    leadingIcon = if (mode == TransferMode.REAL_TIME) Icons.Rounded.CreditScore else Icons.Rounded.CalendarMonth,
                    onClick = { onTransferMode(mode) }
                )
            }
        }
        Text(state.transferMode.caption, color = Color.Gray)
        if (state.transferMode != TransferMode.REAL_TIME) {
            NusaInput(state.scheduleDate, "Schedule date", onValueChange = onScheduleDate)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onToggleSaveBeneficiary() }
                .background(BankGreen.copy(alpha = .08f), RoundedCornerShape(20.dp))
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(if (state.saveBeneficiary) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder, contentDescription = null, tint = BankGreen)
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text("Save beneficiary", color = BankBlue, fontWeight = FontWeight.ExtraBold)
                Text("Keep trusted receiver for the next transfer", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
        }
    }

    RiskReviewCard(state)

    if (state.errorMessage != null) Text(state.errorMessage, color = MaterialTheme.colorScheme.error)
    NusaPrimaryButton(
        if (state.isLoading) "Checking recipient" else "Continue to Secure Review",
        enabled = !state.isLoading,
        onClick = onInquiry
    )
}

@Composable
private fun ConfirmationView(state: TransferUiState, onProceedToPin: () -> Unit, onEdit: () -> Unit) {
    SoftCard {
        val inquiry = state.inquiry
        Text("Confirm Transfer", fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleLarge, color = BankBlue)
        Text("Please review receiver, fee, limit impact, and security status before PIN authorization", color = Color.Gray)
        InfoRow("Receiver", inquiry?.destinationAccountName.orEmpty())
        InfoRow("Account", inquiry?.destinationAccountNumber.orEmpty())
        InfoRow("Bank", inquiry?.bankCode.orEmpty())
        InfoRow("Mode", state.transferMode.label)
        InfoRow("Schedule", state.scheduleDate)
        Spacer(Modifier.height(4.dp))
        Text(
            MoneyFormatter.rupiah(inquiry?.amount ?: 0),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = BankGreen
        )
        InfoRow("Admin fee", MoneyFormatter.rupiah(inquiry?.adminFee ?: state.policyDecision?.estimatedFee ?: 0))
        InfoRow("Total debit", MoneyFormatter.rupiah(inquiry?.totalAmount ?: ((inquiry?.amount ?: 0) + (state.policyDecision?.estimatedFee ?: 0))))
        InfoRow("Authorization", state.policyDecision?.requiredAuthorization.orEmpty())
    }

    RiskReviewCard(state)

    SoftCard {
        InfoBanner(Icons.Rounded.VerifiedUser, "Authorization policy", "PIN required. Large transfer guard stays active until receipt is issued.")
        NusaPrimaryButton("Authorize with PIN", onClick = onProceedToPin)
        NusaSecondaryButton("Edit transfer details", onClick = onEdit)
    }
}

@Composable
private fun PinAuthorizationView(state: TransferUiState, onPin: (String) -> Unit, onExecute: () -> Unit) {
    SoftCard {
        Text("Enter Transaction PIN", fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleLarge, color = BankBlue)
        Text("PIN is used only for this authorization and is never stored locally", color = Color.Gray)
        InfoBanner(Icons.Rounded.Lock, "Secure input", "Six digit PIN, encrypted transport, token interceptor active")
        NusaInput(
            state.pin,
            "6 digit PIN",
            visualTransformation = PasswordVisualTransformation(),
            onValueChange = onPin
        )
        if (state.errorMessage != null) Text(state.errorMessage, color = MaterialTheme.colorScheme.error)
        NusaPrimaryButton(
            if (state.isLoading) "Processing securely" else "Execute Transfer",
            enabled = !state.isLoading,
            onClick = onExecute
        )
    }
}

@Composable
private fun ReceiptView(state: TransferUiState, onBackHome: () -> Unit) {
    SoftCard {
        val receipt = state.receipt
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(Positive.copy(alpha = .12f), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.ReceiptLong, contentDescription = null, tint = Positive) }
            Spacer(Modifier.width(12.dp))
            Column {
                Text("Transfer Successful", fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleLarge, color = Positive)
                Text("Receipt has been generated securely", color = Color.Gray)
            }
        }
        InfoRow("Reference", receipt?.referenceNumber.orEmpty())
        InfoRow("Receiver", receipt?.destinationAccountName.orEmpty())
        InfoRow("Date", receipt?.transactionDate.orEmpty())
        Text(
            MoneyFormatter.rupiah(receipt?.totalAmount ?: 0),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = BankGreen
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            BrandChip("Share", false, modifier = Modifier.weight(1f), leadingIcon = Icons.Rounded.ReceiptLong) {}
            BrandChip("Favorite", true, modifier = Modifier.weight(1f), leadingIcon = Icons.Rounded.Favorite) {}
        }
        NusaPrimaryButton("Back to Dashboard", onClick = onBackHome)
    }
}

@Composable
private fun BeneficiaryCard(beneficiary: Beneficiary, selected: Boolean, onClick: () -> Unit) {
    SoftCard(
        modifier = Modifier
            .width(214.dp)
            .clickable { onClick() }
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(if (selected) BankGreen else BankGold.copy(alpha = .18f), RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.Person, contentDescription = null, tint = if (selected) Color.White else BankGreen) }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(beneficiary.accountName, color = BankBlue, fontWeight = FontWeight.ExtraBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(beneficiary.bankName, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
        }
        Text(beneficiary.accountNumber, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun RiskReviewCard(state: TransferUiState) {
    val decision = state.policyDecision
    val tone = policyTone(decision?.riskLevel)
    SoftCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(tone.copy(alpha = .14f), RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.Security, contentDescription = null, tint = tone) }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(decision?.title ?: "Precision risk review", color = BankBlue, fontWeight = FontWeight.ExtraBold)
                Text(decision?.summary ?: state.riskLevel.label, color = tone, fontWeight = FontWeight.SemiBold)
            }
            StatusPill("${decision?.trustScore ?: 100}%", tone)
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CompactPolicyMetric("Daily limit", MoneyFormatter.rupiah(state.dailyLimit), Modifier.weight(1f))
            CompactPolicyMetric("Available", MoneyFormatter.rupiah(state.sourceAvailableBalance), Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CompactPolicyMetric("Fee", MoneyFormatter.rupiah(decision?.estimatedFee ?: 0), Modifier.weight(1f))
            CompactPolicyMetric("After limit", MoneyFormatter.rupiah(decision?.remainingLimitAfterTransfer ?: (state.dailyLimit - state.usedLimit)), Modifier.weight(1f))
        }

        decision?.findings?.take(4)?.forEach { finding ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(policyTone(finding.severity).copy(alpha = .08f), RoundedCornerShape(18.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(policyTone(finding.severity), RoundedCornerShape(8.dp))
                )
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(finding.label, color = BankBlue, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.bodyMedium)
                    Text(finding.description, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun CompactPolicyMetric(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(BankBlue.copy(alpha = .05f), RoundedCornerShape(18.dp))
            .padding(12.dp)
    ) {
        Text(label, color = Color.Gray, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
        Text(value, color = BankBlue, fontWeight = FontWeight.ExtraBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun InfoBanner(icon: ImageVector, title: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(BankBlue.copy(alpha = .06f), RoundedCornerShape(20.dp))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = BankGreen)
        Spacer(Modifier.width(10.dp))
        Column {
            Text(title, color = BankBlue, fontWeight = FontWeight.ExtraBold)
            Text(value, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth()) {
        Text(label, color = Color.Gray, modifier = Modifier.weight(.42f))
        Text(value, color = BankBlue, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(.58f), maxLines = 2, overflow = TextOverflow.Ellipsis)
    }
}

private fun riskTone(risk: RiskLevel): Color = when (risk) {
    RiskLevel.LOW -> Positive
    RiskLevel.MEDIUM -> BankGold
    RiskLevel.HIGH -> Negative
}

private fun policyTone(risk: TransferRiskLevel?): Color = when (risk) {
    TransferRiskLevel.LOW -> Positive
    TransferRiskLevel.MEDIUM -> BankGold
    TransferRiskLevel.HIGH, TransferRiskLevel.BLOCKED -> Negative
    null -> Positive
}
