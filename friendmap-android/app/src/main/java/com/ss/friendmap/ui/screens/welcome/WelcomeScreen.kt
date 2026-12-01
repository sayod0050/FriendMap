package com.ss.friendmap.ui.screens.welcome

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Login
import androidx.compose.material.icons.rounded.PersonAdd
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ss.friendmap.localization.FriendMapStrings
import com.ss.friendmap.ui.components.FriendMapLogo
import com.ss.friendmap.ui.components.GradientPrimaryButton
import com.ss.friendmap.ui.components.SSDeveloperBadge
import com.ss.friendmap.ui.theme.AccentBlueBright
import com.ss.friendmap.ui.theme.AccentPurpleBright
import com.ss.friendmap.ui.theme.NavyBackground
import com.ss.friendmap.ui.theme.NavyBorder
import com.ss.friendmap.ui.theme.NavyDeep
import com.ss.friendmap.ui.theme.NavySurface
import com.ss.friendmap.ui.theme.StatusEmerald
import com.ss.friendmap.ui.theme.TextMuted
import com.ss.friendmap.ui.theme.TextPrimary
import com.ss.friendmap.ui.theme.TextSecondary

private enum class AuthPreviewMode {
    NONE,
    CREATE_ACCOUNT,
    LOGIN
}

@Composable
fun WelcomeScreen(
    strings: FriendMapStrings,
    onEnterApp: () -> Unit
) {
    var authDialogMode by remember { mutableStateOf(AuthPreviewMode.NONE) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(NavyDeep, NavyBackground, NavyDeep))
            )
            .safeDrawingPadding()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            FriendMapLogo(size = 92.dp, animatedPulse = true)
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = strings.appName,
                style = MaterialTheme.typography.displaySmall,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = strings.tagline,
                style = MaterialTheme.typography.titleMedium,
                color = AccentBlueBright,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = strings.welcomeIntro,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Privacy Explanation Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(NavySurface)
                    .border(1.dp, NavyBorder, RoundedCornerShape(22.dp))
                    .padding(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Shield,
                        contentDescription = null,
                        tint = StatusEmerald,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = strings.privacyPromiseTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = strings.privacyPromiseBody,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(StatusEmerald.copy(alpha = 0.10f))
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = null,
                        tint = StatusEmerald,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "No secret background tracking • Explicit consent only",
                        style = MaterialTheme.typography.labelMedium,
                        color = StatusEmerald
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f, fill = true))
            Spacer(modifier = Modifier.height(24.dp))

            GradientPrimaryButton(
                text = strings.createAccount,
                icon = Icons.Rounded.PersonAdd,
                onClick = { authDialogMode = AuthPreviewMode.CREATE_ACCOUNT },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = { authDialogMode = AuthPreviewMode.LOGIN },
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, NavyBorder),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = NavySurface,
                    contentColor = TextPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Login,
                    contentDescription = null,
                    tint = AccentPurpleBright,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = strings.login,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            TextButton(onClick = onEnterApp) {
                Text(
                    text = strings.continueDemoPreview,
                    style = MaterialTheme.typography.labelLarge,
                    color = AccentBlueBright
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            SSDeveloperBadge()
            Spacer(modifier = Modifier.height(8.dp))
        }
    }

    if (authDialogMode != AuthPreviewMode.NONE) {
        var email by remember { mutableStateOf("") }
        var username by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { authDialogMode = AuthPreviewMode.NONE },
            containerColor = NavySurface,
            title = {
                Text(
                    text = if (authDialogMode == AuthPreviewMode.CREATE_ACCOUNT) {
                        "${strings.createAccount} (Phase 1 Preview)"
                    } else {
                        "${strings.login} (Phase 1 Preview)"
                    },
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Firebase Authentication connects in Phase 2. Continuing opens the Phase 1 DEMO workspace.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted
                    )
                    if (authDialogMode == AuthPreviewMode.CREATE_ACCOUNT) {
                        OutlinedTextField(
                            value = username,
                            onValueChange = { username = it },
                            label = { Text("Username (e.g. @sayod123)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email address") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        authDialogMode = AuthPreviewMode.NONE
                        onEnterApp()
                    }
                ) {
                    Text("Enter DEMO App", color = AccentBlueBright)
                }
            },
            dismissButton = {
                TextButton(onClick = { authDialogMode = AuthPreviewMode.NONE }) {
                    Text("Cancel", color = TextMuted)
                }
            }
        )
    }
}
