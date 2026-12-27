package com.example.fridgecheck.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fridgecheck.data.cleanInputIngredient

// Common Warm Playful Theme Colors
private val WarmBg = Color(0xFFFFFBF0)         // Warm soft butter background
private val CardBg = Color.White
private val VibrantOrange = Color(0xFFFF7A00)  // Energetic warm orange
private val MintGreen = Color(0xFF10B981)      // Fresh kitchen mint
private val DarkPlum = Color(0xFF2D143D)       // Rich deep plum text
private val WarmTint = Color(0xFFFFECD1)       // Soft peach/butter tint
private val MintTint = Color(0xFFE8F8F2)       // Soft mint tint for selected items
private val BorderColor = Color(0xFFF0E5D8)    // Subtle bento outline
private val MutedText = Color(0xFF8A7A8F)      // Soft plum gray

/**
 * Reusable, mathematically centered back button with a round background.
 * Kept for backward compatibility across the app (e.g. Camera and Recipe views).
 */
@Composable
fun CircularBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val arrowColor = MaterialTheme.colorScheme.onSurface
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
        modifier = modifier.size(40.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(16.dp)) {
                val stroke = 2.2.dp.toPx()
                val midY = size.height / 2f
                val headX = size.width * 0.45f

                // Central horizontal line
                drawLine(
                    color = arrowColor,
                    start = Offset(0.5.dp.toPx(), midY),
                    end = Offset(size.width - 0.5.dp.toPx(), midY),
                    strokeWidth = stroke,
                    cap = StrokeCap.Round
                )
                // Top diagonal wing
                drawLine(
                    color = arrowColor,
                    start = Offset(0.5.dp.toPx(), midY),
                    end = Offset(headX, midY - 6.dp.toPx()),
                    strokeWidth = stroke,
                    cap = StrokeCap.Round
                )
                // Bottom diagonal wing
                drawLine(
                    color = arrowColor,
                    start = Offset(0.5.dp.toPx(), midY),
                    end = Offset(headX, midY + 6.dp.toPx()),
                    strokeWidth = stroke,
                    cap = StrokeCap.Round
                )
            }
        }
    }
}

/**
 * Playful circular back button matching the warm theme.
 */
@Composable
private fun PlayfulBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = WarmTint,
        border = BorderStroke(1.dp, VibrantOrange.copy(alpha = 0.25f)),
        modifier = modifier.size(42.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Canvas(modifier = Modifier.size(16.dp)) {
                val strokeW = 2.4.dp.toPx()
                val arrowPath = Path().apply {
                    moveTo(size.width * 0.75f, size.height * 0.15f)
                    lineTo(size.width * 0.25f, size.height * 0.5f)
                    lineTo(size.width * 0.75f, size.height * 0.85f)
                }
                drawPath(arrowPath, color = VibrantOrange, style = Stroke(width = strokeW, cap = StrokeCap.Round))
            }
        }
    }
}

/**
 * Custom Detailed Salt Shaker Mascot Vector Icon (Hero banner version)
 */
@Composable
private fun PantrySaltShakerHero(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val strokeW = 1.8.dp.toPx()
        val plum = DarkPlum
        val mint = MintGreen

        // Metallic Dome Cap
        val capPath = Path().apply {
            moveTo(w * 0.28f, h * 0.32f)
            lineTo(w * 0.28f, h * 0.22f)
            quadraticTo(w * 0.50f, h * 0.08f, w * 0.72f, h * 0.22f)
            lineTo(w * 0.72f, h * 0.32f)
            close()
        }
        drawPath(capPath, color = Color(0xFFE2E8F0))
        drawPath(capPath, color = plum, style = Stroke(width = strokeW))

        // Cap Perforation Holes (Dispenser holes)
        drawCircle(plum, radius = strokeW * 0.8f, center = Offset(w * 0.40f, h * 0.22f))
        drawCircle(plum, radius = strokeW * 0.8f, center = Offset(w * 0.50f, h * 0.18f))
        drawCircle(plum, radius = strokeW * 0.8f, center = Offset(w * 0.60f, h * 0.22f))
        drawCircle(plum, radius = strokeW * 0.6f, center = Offset(w * 0.45f, h * 0.27f))
        drawCircle(plum, radius = strokeW * 0.6f, center = Offset(w * 0.55f, h * 0.27f))

        // Glass Body
        val bodyPath = Path().apply {
            moveTo(w * 0.30f, h * 0.32f)
            lineTo(w * 0.18f, h * 0.86f)
            quadraticTo(w * 0.50f, h * 0.94f, w * 0.82f, h * 0.86f)
            lineTo(w * 0.70f, h * 0.32f)
            close()
        }
        drawPath(bodyPath, color = Color(0xFFF7FCFA))
        drawPath(bodyPath, color = plum, style = Stroke(width = strokeW))

        // Salt fill inside (Curved surface line)
        val saltPath = Path().apply {
            moveTo(w * 0.23f, h * 0.54f)
            quadraticTo(w * 0.50f, h * 0.48f, w * 0.77f, h * 0.54f)
            lineTo(w * 0.80f, h * 0.84f)
            quadraticTo(w * 0.50f, h * 0.91f, w * 0.20f, h * 0.84f)
            close()
        }
        drawPath(saltPath, color = mint.copy(alpha = 0.28f))

        // Salt Crystals
        drawCircle(mint, radius = strokeW * 0.7f, center = Offset(w * 0.42f, h * 0.66f))
        drawCircle(mint, radius = strokeW * 0.7f, center = Offset(w * 0.58f, h * 0.62f))
        drawCircle(mint, radius = strokeW * 0.6f, center = Offset(w * 0.50f, h * 0.75f))
        drawCircle(mint, radius = strokeW * 0.6f, center = Offset(w * 0.36f, h * 0.76f))
        drawCircle(mint, radius = strokeW * 0.6f, center = Offset(w * 0.65f, h * 0.74f))

        // Cute mini Kawaii smile on glass body
        drawCircle(plum, radius = strokeW * 0.9f, center = Offset(w * 0.42f, h * 0.42f))
        drawCircle(plum, radius = strokeW * 0.9f, center = Offset(w * 0.58f, h * 0.42f))
        val smilePath = Path().apply {
            moveTo(w * 0.47f, h * 0.45f)
            quadraticTo(w * 0.50f, h * 0.49f, w * 0.53f, h * 0.45f)
        }
        drawPath(smilePath, color = plum, style = Stroke(width = strokeW * 0.9f, cap = StrokeCap.Round))

        // Rosy Cheeks
        drawCircle(Color(0xFFFFB3B3), radius = strokeW * 0.8f, center = Offset(w * 0.36f, h * 0.45f))
        drawCircle(Color(0xFFFFB3B3), radius = strokeW * 0.8f, center = Offset(w * 0.64f, h * 0.45f))
    }
}

/**
 * Adorable mini fridge mascot for the empty state.
 */
@Composable
private fun MiniFridgeMascot(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val plum = DarkPlum
        val orange = VibrantOrange
        val strokeW = 1.6.dp.toPx()

        // Fridge Body
        drawRoundRect(
            color = Color(0xFFF7F5F0),
            topLeft = Offset(w * 0.08f, h * 0.06f),
            size = Size(w * 0.84f, h * 0.82f),
            cornerRadius = CornerRadius(w * 0.18f, w * 0.18f)
        )
        drawRoundRect(
            color = plum,
            topLeft = Offset(w * 0.08f, h * 0.06f),
            size = Size(w * 0.84f, h * 0.82f),
            cornerRadius = CornerRadius(w * 0.18f, w * 0.18f),
            style = Stroke(width = strokeW)
        )

        // Freezer split line
        val splitY = h * 0.36f
        drawLine(
            color = plum,
            start = Offset(w * 0.08f, splitY),
            end = Offset(w * 0.92f, splitY),
            strokeWidth = strokeW
        )

        // Top Handle
        drawRoundRect(
            color = orange,
            topLeft = Offset(w * 0.16f, h * 0.16f),
            size = Size(w * 0.10f, h * 0.14f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f)
        )
        // Bottom Handle
        drawRoundRect(
            color = orange,
            topLeft = Offset(w * 0.16f, h * 0.44f),
            size = Size(w * 0.10f, h * 0.22f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f)
        )

        // Happy Kawaii Face on lower door
        drawCircle(color = plum, radius = w * 0.045f, center = Offset(w * 0.46f, h * 0.54f))
        drawCircle(color = Color.White, radius = w * 0.018f, center = Offset(w * 0.45f, h * 0.53f))
        drawCircle(color = plum, radius = w * 0.045f, center = Offset(w * 0.74f, h * 0.54f))
        drawCircle(color = Color.White, radius = w * 0.018f, center = Offset(w * 0.73f, h * 0.53f))

        // Rosy Cheeks
        drawCircle(color = Color(0xFFFFB3B3), radius = w * 0.045f, center = Offset(w * 0.38f, h * 0.58f))
        drawCircle(color = Color(0xFFFFB3B3), radius = w * 0.045f, center = Offset(w * 0.82f, h * 0.58f))

        // Open Smile
        val mouthPath = Path().apply {
            moveTo(w * 0.53f, h * 0.57f)
            quadraticTo(w * 0.60f, h * 0.65f, w * 0.67f, h * 0.57f)
        }
        drawPath(mouthPath, color = plum, style = Stroke(width = strokeW * 0.9f, cap = StrokeCap.Round))

        // Little Strawberry Magnet on freezer
        drawCircle(color = Color(0xFFFF5252), radius = w * 0.06f, center = Offset(w * 0.72f, h * 0.22f))
        drawCircle(color = Color(0xFF4CAF50), radius = w * 0.025f, center = Offset(w * 0.72f, h * 0.16f))

        // Feet
        drawRoundRect(
            color = plum,
            topLeft = Offset(w * 0.20f, h * 0.88f),
            size = Size(w * 0.16f, h * 0.06f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f)
        )
        drawRoundRect(
            color = plum,
            topLeft = Offset(w * 0.64f, h * 0.88f),
            size = Size(w * 0.16f, h * 0.06f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f)
        )
    }
}

/**
 * Full page for viewing and modifying pantry staples with Playful Bento theme.
 * Allows users to toggle staples active/inactive, delete staples, or restore 9 defaults.
 */
@Composable
fun DefaultIngredientsPage(
    defaultIngredients: Set<String>,
    allStaples: Set<String> = defaultIngredients,
    onStaplesChange: ((allStaples: Set<String>, activeStaples: Set<String>) -> Unit)? = null,
    onIngredientsChange: ((Set<String>) -> Unit)? = null,
    onResetDefaults: () -> Unit,
    onClose: () -> Unit,
) {
    BackHandler(onBack = onClose)

    var customInput by remember { mutableStateOf("") }

    val updateStaples = { newAll: Set<String>, newActive: Set<String> ->
        if (onStaplesChange != null) {
            onStaplesChange(newAll, newActive)
        } else {
            onIngredientsChange?.invoke(newActive)
        }
    }

    val handleAdd = {
        if (customInput.isNotBlank()) {
            val newItems = customInput.split(",")
                .map { cleanInputIngredient(it) }
                .filter { it.isNotEmpty() }
            val updatedAll = allStaples + newItems
            val updatedActive = defaultIngredients + newItems
            updateStaples(updatedAll, updatedActive)
            customInput = ""
        }
    }

    val toggleItem = { item: String ->
        val isCurrentlyActive = defaultIngredients.any { it.equals(item, ignoreCase = true) }
        val updatedActive = if (isCurrentlyActive) {
            defaultIngredients.filterNot { it.equals(item, ignoreCase = true) }.toSet()
        } else {
            defaultIngredients + item
        }
        updateStaples(allStaples, updatedActive)
    }

    val deleteItem = { item: String ->
        val updatedAll = allStaples.filterNot { it.equals(item, ignoreCase = true) }.toSet()
        val updatedActive = defaultIngredients.filterNot { it.equals(item, ignoreCase = true) }.toSet()
        updateStaples(updatedAll, updatedActive)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(18.dp))

            // Header Bar: Back button, Title & dynamic subtitle, Reset Defaults action
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PlayfulBackButton(onClick = onClose)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = "Pantry Staples",
                            fontFamily = FontFamily.Cursive,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = VibrantOrange
                        )
                        Text(
                            text = when {
                                allStaples.isEmpty() -> "0 items configured"
                                defaultIngredients.size == allStaples.size ->
                                    "${defaultIngredients.size} item${if (defaultIngredients.size == 1) "" else "s"} assumed on hand"
                                else ->
                                    "${defaultIngredients.size} of ${allStaples.size} items active"
                            },
                            fontSize = 12.sp,
                            color = MutedText,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Reset Defaults Action Pill
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = WarmTint,
                    modifier = Modifier.clickable { onResetDefaults() }
                ) {
                    Text(
                        text = "Reset Defaults",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = VibrantOrange,
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Hero Banner Card: Explaining Pantry Staples
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardBg),
                border = BorderStroke(1.2.dp, BorderColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PantrySaltShakerHero(modifier = Modifier.size(50.dp, 60.dp))

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MintTint
                        ) {
                            Text(
                                text = "PANTRY ESSENTIALS",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = MintGreen,
                                letterSpacing = 0.6.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Ingredients you assume you always keep at home. Recipes automatically count these as owned!",
                            fontSize = 12.sp,
                            color = DarkPlum.copy(alpha = 0.85f),
                            lineHeight = 16.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Add Custom Staple Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardBg),
                border = BorderStroke(1.2.dp, BorderColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Add Custom Staple",
                        fontFamily = FontFamily.Serif,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkPlum
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = customInput,
                            onValueChange = { customInput = it },
                            placeholder = {
                                Text(
                                    text = "e.g. olive oil, cumin, honey...",
                                    fontSize = 13.sp,
                                    color = MutedText
                                )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = WarmBg,
                                unfocusedContainerColor = WarmBg,
                                focusedBorderColor = VibrantOrange,
                                unfocusedBorderColor = BorderColor,
                                focusedTextColor = DarkPlum,
                                unfocusedTextColor = DarkPlum
                            ),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                            keyboardActions = KeyboardActions(onDone = { handleAdd() }),
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Button(
                            onClick = { handleAdd() },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = VibrantOrange),
                            modifier = Modifier.height(52.dp)
                        ) {
                            Text(
                                text = "+ Add",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Add one by one, or separate multiple by ,",
                        fontSize = 11.sp,
                        color = MutedText,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Staples Section Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Pantry Staples (${allStaples.size})",
                    fontFamily = FontFamily.Serif,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkPlum
                )
                if (allStaples.isNotEmpty()) {
                    Text(
                        text = "Tap to toggle • ✕ to remove",
                        fontSize = 11.sp,
                        color = MutedText,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (allStaples.isEmpty()) {
                // Empty Pantry Bento Card
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = CardBg),
                    border = BorderStroke(1.2.dp, BorderColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 26.dp, horizontal = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        MiniFridgeMascot(modifier = Modifier.size(62.dp, 74.dp))

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "No staples configured!",
                            fontFamily = FontFamily.Serif,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkPlum
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Without pantry staples, recipes will treat every basic item (like salt, pepper & oil) as required.",
                            fontSize = 12.sp,
                            color = MutedText,
                            textAlign = TextAlign.Center,
                            lineHeight = 17.sp,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { onResetDefaults() },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MintGreen),
                            modifier = Modifier.height(44.dp)
                        ) {
                            Text(
                                text = "Restore 9 Default Staples",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            } else {
                // Chunky Bento Chips (Tap chip to toggle, tap ✕ to delete)
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    allStaples.sorted().forEach { item ->
                        val isActive = defaultIngredients.any { it.equals(item, ignoreCase = true) }
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isActive) MintTint else CardBg,
                            border = BorderStroke(
                                1.5.dp,
                                if (isActive) MintGreen else BorderColor
                            ),
                            modifier = Modifier.clickable { toggleItem(item) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (isActive) MintGreen else WarmTint,
                                    modifier = Modifier.size(20.dp)
                                ) {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isActive) {
                                            Canvas(modifier = Modifier.size(10.dp)) {
                                                val stroke = 2.dp.toPx()
                                                val checkPath = Path().apply {
                                                    moveTo(size.width * 0.14f, size.height * 0.48f)
                                                    lineTo(size.width * 0.42f, size.height * 0.76f)
                                                    lineTo(size.width * 0.88f, size.height * 0.20f)
                                                }
                                                drawPath(
                                                    path = checkPath,
                                                    color = Color.White,
                                                    style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round)
                                                )
                                            }
                                        } else {
                                            Canvas(modifier = Modifier.size(9.dp)) {
                                                val stroke = 1.8.dp.toPx()
                                                val mid = size.width / 2f
                                                drawLine(
                                                    color = DarkPlum,
                                                    start = Offset(0f, mid),
                                                    end = Offset(size.width, mid),
                                                    strokeWidth = stroke,
                                                    cap = StrokeCap.Round
                                                )
                                                drawLine(
                                                    color = DarkPlum,
                                                    start = Offset(mid, 0f),
                                                    end = Offset(mid, size.height),
                                                    strokeWidth = stroke,
                                                    cap = StrokeCap.Round
                                                )
                                            }
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Text(
                                    text = item,
                                    fontSize = 14.sp,
                                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isActive) DarkPlum else MutedText
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                // Delete cross button (Centered vector Canvas)
                                Surface(
                                    shape = CircleShape,
                                    color = Color.Transparent,
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clickable { deleteItem(item) }
                                ) {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Canvas(modifier = Modifier.size(9.dp)) {
                                            val stroke = 1.8.dp.toPx()
                                            drawLine(
                                                color = MutedText.copy(alpha = 0.7f),
                                                start = Offset(0f, 0f),
                                                end = Offset(size.width, size.height),
                                                strokeWidth = stroke,
                                                cap = StrokeCap.Round
                                            )
                                            drawLine(
                                                color = MutedText.copy(alpha = 0.7f),
                                                start = Offset(0f, size.height),
                                                end = Offset(size.width, 0f),
                                                strokeWidth = stroke,
                                                cap = StrokeCap.Round
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(100.dp))
        }

        // Floating Sticky Bottom Bar
        Surface(
            shadowElevation = 12.dp,
            color = CardBg,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                if (defaultIngredients.isNotEmpty()) {
                    Button(
                        onClick = onClose,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VibrantOrange),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Save & Done (${defaultIngredients.size} Staples)",
                                fontFamily = FontFamily.Serif,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "✓",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                        }
                    }
                } else {
                    Surface(
                        onClick = onClose,
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFF1EBE2),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "Done (0 Staples Active)",
                                fontFamily = FontFamily.Serif,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MutedText
                            )
                        }
                    }
                }
            }
        }
    }
}
