package com.example.carnet.presentation.home.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carnet.ui.theme.CarnetTheme

@Composable
fun BalanceCard(
    balance: Long,
    modifier: Modifier = Modifier
) {
    val isPositive = balance >= 0

    // Gradient premium style carte bancaire fintech
    val backgroundGradient = if (isPositive) {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF0F172A), // Deep Slate Navy
                Color(0xFF1E3A8A), // Royal Blue
                Color(0xFF2563EB)  // Vibrant Blue
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF450A0A), // Dark Maroon
                Color(0xFF991B1B), // Deep Red
                Color(0xFFDC2626)  // Bright Red
            )
        )
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = if (isPositive) Color(0x402563EB) else Color(0x40DC2626)
            ),
        shape = RoundedCornerShape(24.dp),
        color = Color.Transparent
    ) {
        Box(
            modifier = Modifier
                .background(backgroundGradient)
                .padding(22.dp)
        ) {
            // Effet d'arrière-plan avec formes géométriques translucides (style carte bancaire moderne)
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .offset(x = 180.dp, y = (-50).dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.06f))
            )
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .offset(x = 210.dp, y = 40.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.04f))
            )

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                // En-tête : Icône Portefeuille, Titre & Badge de statut
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Icône Portefeuille Canvas
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            WalletCanvasIcon(
                                color = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Text(
                            text = "SOLDE ACTUEL",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.1.sp
                            ),
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }

                    // Badge de statut (Positif / Déficit)
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color.White.copy(alpha = 0.16f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            TrendingCanvasIcon(
                                isUp = isPositive,
                                color = if (isPositive) Color(0xFF4ADE80) else Color(0xFFFCA5A5),
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = if (isPositive) "Positif" else "Déficit",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Montant du solde principal
                Text(
                    text = "${"%,d".format(balance).replace(',', ' ')} Ar",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp,
                        letterSpacing = (-0.5).sp
                    ),
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Séparateur fin translucide
                HorizontalDivider(
                    color = Color.White.copy(alpha = 0.15f),
                    thickness = 1.dp
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Informations de bas de carte
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Aperçu global du compte",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 12.sp
                        ),
                        color = Color.White.copy(alpha = 0.7f)
                    )

                    Text(
                        text = "Devise: Ar",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        color = Color.White.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}

@Composable
fun SummaryCard(
    title: String,
    amount: Long,
    modifier: Modifier = Modifier,
    color: Color
) {
    val isIncome = title.contains("Entrée", ignoreCase = true) || title.contains("Revenu", ignoreCase = true)
    val iconBackgroundColor = color.copy(alpha = 0.12f)
    val cardBorderColor = color.copy(alpha = 0.15f)

    Card(
        modifier = modifier
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(20.dp),
                spotColor = color.copy(alpha = 0.15f)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, cardBorderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(iconBackgroundColor),
                    contentAlignment = Alignment.Center
                ) {
                    ArrowCanvasIcon(
                        isIncome = isIncome,
                        color = color,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "${"%,d".format(amount).replace(',', ' ')} Ar",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                ),
                color = color
            )
        }
    }
}

// -----------------------------------------------------------------------------
// COMPOSANTS CANVAS PERSONNALISÉS (ICÔNES VECTORIELLES SANS DÉPENDANCES SUPPLÉMENTAIRES)
// -----------------------------------------------------------------------------

@Composable
private fun WalletCanvasIcon(
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Corps du portefeuille
        drawRoundRect(
            color = color,
            topLeft = Offset(0f, h * 0.2f),
            size = Size(w, h * 0.75f),
            cornerRadius = CornerRadius(w * 0.15f, w * 0.15f),
            style = Stroke(width = w * 0.1f)
        )

        // Rabat du portefeuille
        drawRoundRect(
            color = color,
            topLeft = Offset(w * 0.55f, h * 0.42f),
            size = Size(w * 0.45f, h * 0.32f),
            cornerRadius = CornerRadius(w * 0.08f, w * 0.08f)
        )

        // Bouton / Fermoir
        drawCircle(
            color = Color.Black.copy(alpha = 0.3f),
            radius = w * 0.05f,
            center = Offset(w * 0.72f, h * 0.58f)
        )
    }
}

@Composable
private fun TrendingCanvasIcon(
    isUp: Boolean,
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val strokeWidth = w * 0.18f

        val path = Path().apply {
            if (isUp) {
                moveTo(w * 0.1f, h * 0.8f)
                lineTo(w * 0.4f, h * 0.5f)
                lineTo(w * 0.65f, h * 0.7f)
                lineTo(w * 0.9f, h * 0.2f)

                // Flèche haut
                moveTo(w * 0.65f, h * 0.2f)
                lineTo(w * 0.9f, h * 0.2f)
                lineTo(w * 0.9f, h * 0.45f)
            } else {
                moveTo(w * 0.1f, h * 0.2f)
                lineTo(w * 0.4f, h * 0.5f)
                lineTo(w * 0.65f, h * 0.3f)
                lineTo(w * 0.9f, h * 0.8f)

                // Flèche bas
                moveTo(w * 0.65f, h * 0.8f)
                lineTo(w * 0.9f, h * 0.8f)
                lineTo(w * 0.9f, h * 0.55f)
            }
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(width = strokeWidth)
        )
    }
}

@Composable
private fun ArrowCanvasIcon(
    isIncome: Boolean,
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val strokeWidth = w * 0.16f

        val path = Path().apply {
            if (isIncome) {
                // Flèche vers le bas (Entrées)
                moveTo(w * 0.5f, h * 0.15f)
                lineTo(w * 0.5f, h * 0.85f)
                moveTo(w * 0.2f, h * 0.55f)
                lineTo(w * 0.5f, h * 0.85f)
                lineTo(w * 0.8f, h * 0.55f)
            } else {
                // Flèche vers le haut (Dépenses)
                moveTo(w * 0.5f, h * 0.85f)
                lineTo(w * 0.5f, h * 0.15f)
                moveTo(w * 0.2f, h * 0.45f)
                lineTo(w * 0.5f, h * 0.15f)
                lineTo(w * 0.8f, h * 0.45f)
            }
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(width = strokeWidth)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BalanceCardPreview() {
    CarnetTheme {
        Column(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            BalanceCard(balance = 1250000)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SummaryCard(
                    title = "Entrées",
                    amount = 1800000,
                    color = Color(0xFF16A34A),
                    modifier = Modifier.weight(1f)
                )

                SummaryCard(
                    title = "Dépenses",
                    amount = 550000,
                    color = Color(0xFFDC2626),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
