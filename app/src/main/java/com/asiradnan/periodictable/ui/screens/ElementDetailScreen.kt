package com.asiradnan.periodictable.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.asiradnan.periodictable.data.Element
import com.asiradnan.periodictable.i18n.AppLanguage
import com.asiradnan.periodictable.i18n.localizedName
import com.asiradnan.periodictable.i18n.strings
import com.asiradnan.periodictable.ui.theme.categoryPalette
import com.asiradnan.periodictable.utils.formatElectronConfiguration

@Composable
fun ElementDetailScreen(
    element: Element,
    isDarkTheme: Boolean,
    language: AppLanguage,
    onBackClick: () -> Unit,
    showBackButton: Boolean = true
) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val colorScheme = MaterialTheme.colorScheme
    val palette = categoryPalette(element.kind, isDarkTheme)
    val strings = language.strings()
    val scrollState = rememberScrollState()

    val isCompact = screenWidth < 600.dp
    val boxSize = if (isCompact) 104.dp else 136.dp
    val topSpacing = if (isCompact) 12.dp else 28.dp
    val fontSizeLarge = if (isCompact) 38.sp else 48.sp
    val fontSizeMedium = if (isCompact) 26.sp else 36.sp
    val fontSizeSmall = if (isCompact) 14.sp else 17.sp
    val superscriptSize = if (isCompact) 10.sp else 12.sp

    val formattedConfig = remember(element.electronConfiguration, superscriptSize) {
        formatElectronConfiguration(element.electronConfiguration, superscriptSize)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorScheme.background)
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (showBackButton) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = strings.backDesc,
                        tint = colorScheme.onBackground
                    )
                }
            }
        } else {
            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.height(topSpacing))

        // Hero Symbol Tile
        Box(
            modifier = Modifier
                .size(boxSize)
                .background(
                    color = palette.container,
                    shape = RoundedCornerShape(24.dp)
                )
                .border(
                    border = BorderStroke(1.5.dp, palette.border),
                    shape = RoundedCornerShape(24.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = language.formatDigits(element.atomicNumber.toString()),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 12.dp, top = 10.dp),
                color = palette.accent.copy(alpha = 0.85f)
            )

            Text(
                text = element.symbol,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                fontSize = fontSizeLarge,
                color = palette.accent
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Element Name
        Text(
            text = element.localizedName(language),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold,
            fontSize = fontSizeMedium,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Category Pill
        Surface(
            color = palette.container,
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, palette.border)
        ) {
            Text(
                text = strings.kindLabel(element.kind),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                color = palette.accent,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Formatted Electron Configuration (with superscripts)
        Text(
            text = formattedConfig,
            style = MaterialTheme.typography.bodyMedium,
            color = colorScheme.onSurfaceVariant,
            fontSize = fontSizeSmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(if (isCompact) 24.dp else 40.dp))

        // Card 1: Atomic Structure (Protons / Neutrons / Electrons)
        DetailSectionCard(
            title = strings.sectionAtomicStructure,
            isDarkTheme = isDarkTheme
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ParticleStat(
                    label = strings.labelProtons,
                    value = language.formatDigits(element.atomicNumber.toString()),
                    accentColor = palette.accent
                )
                ParticleStat(
                    label = strings.labelNeutrons,
                    value = element.neutronCount?.toString()?.let(language::formatDigits)
                        ?: strings.notAvailable,
                    accentColor = palette.accent
                )
                ParticleStat(
                    label = strings.labelElectrons,
                    value = language.formatDigits(element.atomicNumber.toString()),
                    accentColor = palette.accent
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Card 2: Properties
        DetailSectionCard(
            title = strings.sectionProperties,
            isDarkTheme = isDarkTheme
        ) {
            DetailRow(
                label = strings.labelAtomicMass,
                value = element.atomicMass?.toString()?.let(language::formatDigits)
                    ?: strings.notAvailable,
                fontSize = fontSizeSmall
            )
            SectionDivider()
            DetailRow(
                label = strings.labelState,
                value = strings.stateLabel(element.state),
                fontSize = fontSizeSmall
            )
            SectionDivider()
            DetailRow(
                label = strings.labelElectronegativity,
                value = element.electronegativity?.toString()?.let(language::formatDigits)
                    ?: strings.notAvailable,
                fontSize = fontSizeSmall
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Card 3: Position
        DetailSectionCard(
            title = strings.sectionPosition,
            isDarkTheme = isDarkTheme
        ) {
            DetailRow(
                label = strings.labelKind,
                value = strings.kindLabel(element.kind),
                fontSize = fontSizeSmall
            )
            SectionDivider()
            DetailRow(
                label = strings.labelGroup,
                value = element.group?.toString()?.let(language::formatDigits)
                    ?: strings.notAvailable,
                fontSize = fontSizeSmall
            )
            SectionDivider()
            DetailRow(
                label = strings.labelPeriod,
                value = element.period?.toString()?.let(language::formatDigits)
                    ?: strings.notAvailable,
                fontSize = fontSizeSmall
            )
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

@Composable
private fun DetailSectionCard(
    title: String,
    isDarkTheme: Boolean,
    content: @Composable ColumnScope.() -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val cardColor = if (isDarkTheme) {
        colorScheme.surfaceVariant.copy(alpha = 0.55f)
    } else {
        colorScheme.onBackground.copy(alpha = 0.04f)
    }
    val borderColor = colorScheme.onBackground.copy(alpha = if (isDarkTheme) 0.10f else 0.08f)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = cardColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 10.dp)
            )
            content()
        }
    }
}

@Composable
private fun ParticleStat(
    label: String,
    value: String,
    accentColor: androidx.compose.ui.graphics.Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = accentColor
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SectionDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 8.dp),
        thickness = 0.5.dp,
        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f)
    )
}

@Composable
fun DetailRow(
    label: String,
    value: String,
    fontSize: TextUnit
) {
    val colorScheme = MaterialTheme.colorScheme

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = colorScheme.onSurfaceVariant,
            fontSize = fontSize
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = colorScheme.onBackground,
            fontSize = fontSize
        )
    }
}
