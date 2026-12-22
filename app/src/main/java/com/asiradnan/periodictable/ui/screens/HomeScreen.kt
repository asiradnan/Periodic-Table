package com.asiradnan.periodictable.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.asiradnan.periodictable.R
import com.asiradnan.periodictable.data.Element
import com.asiradnan.periodictable.data.ElementFilter
import com.asiradnan.periodictable.data.elementFilterOptions
import com.asiradnan.periodictable.i18n.AppLanguage
import com.asiradnan.periodictable.i18n.localizedName
import com.asiradnan.periodictable.i18n.strings
import com.asiradnan.periodictable.ui.theme.categoryPalette

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    isDarkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit,
    language: AppLanguage,
    onLanguageChanged: (AppLanguage) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    selectedFilter: ElementFilter,
    onFilterSelected: (ElementFilter) -> Unit,
    filteredElements: List<Element>,
    onElementClick: (Int) -> Unit,
    selectedAtomicNumber: Int? = null,
) {
    val searchState = rememberTextFieldState(initialText = searchQuery)
    var showLanguageSheet by rememberSaveable { mutableStateOf(false) }
    val colorScheme = MaterialTheme.colorScheme
    val strings = language.strings()
    val focusManager = LocalFocusManager.current

    LaunchedEffect(Unit) {
        focusManager.clearFocus()
    }

    LaunchedEffect(searchState) {
        snapshotFlow { searchState.text.toString() }
            .collect { text ->
                if (text != searchQuery) {
                    onSearchQueryChange(text)
                }
            }
    }

    if (showLanguageSheet) {
        ModalBottomSheet(
            onDismissRequest = { showLanguageSheet = false },
            containerColor = colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 24.dp)
            ) {
                Text(
                    text = strings.chooseLanguageTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(AppLanguage.entries, key = { it.code }) { option ->
                        val isSelected = option == language
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 52.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isSelected) colorScheme.primary.copy(alpha = 0.12f)
                                    else colorScheme.surface
                                )
                                .clickable {
                                    onLanguageChanged(option)
                                    showLanguageSheet = false
                                }
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = option.nativeName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                    color = if (isSelected) colorScheme.primary else colorScheme.onSurface
                                )
                                if (option.englishName != option.nativeName) {
                                    Text(
                                        text = option.englishName,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Theme Toggle
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onThemeChanged(!isDarkTheme) }
                    .padding(horizontal = 8.dp)
            ) {
                Icon(
                    imageVector = if (isDarkTheme) ImageVector.vectorResource(id = R.drawable.light_mode_24dp_5f6368_fill0_wght400_grad0_opsz24) else ImageVector.vectorResource(
                        id = R.drawable.dark_mode_24dp_5f6368_fill0_wght400_grad0_opsz24
                    ),
                    contentDescription = strings.toggleThemeDesc,
                    tint = colorScheme.onBackground
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isDarkTheme) strings.light else strings.dark,
                    color = colorScheme.onBackground
                )
            }

            // Language Picker Trigger
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { showLanguageSheet = true }
                    .padding(horizontal = 8.dp)
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(id = R.drawable.language_24dp_5f6368_fill0_wght400_grad0_opsz24),
                    contentDescription = strings.toggleLanguageDesc,
                    tint = colorScheme.onBackground
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = language.nativeName,
                    color = colorScheme.onBackground
                )
            }
        }

        // Search Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .shadow(
                    elevation = 2.dp,
                    shape = RoundedCornerShape(24.dp)
                )
                .background(
                    color = colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(24.dp)
                ),
            contentAlignment = Alignment.CenterStart
        ) {
            BasicTextField(
                state = searchState,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 4.dp),
                lineLimits = TextFieldLineLimits.SingleLine,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                onKeyboardAction = { focusManager.clearFocus() },
                decorator = { innerTextField ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = strings.searchDesc,
                            tint = colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (searchState.text.isEmpty()) {
                                Text(
                                    text = strings.searchPlaceholder,
                                    color = colorScheme.onSurfaceVariant,
                                    fontSize = 14.sp
                                )
                            }
                            innerTextField()
                        }
                        if (searchState.text.isNotEmpty()) {
                            IconButton(
                                onClick = { searchState.clearText() },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = strings.clearSearchDesc,
                                    tint = colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                },
                cursorBrush = SolidColor(colorScheme.onBackground),
                textStyle = LocalTextStyle.current.copy(
                    color = colorScheme.onSurface,
                    fontSize = 14.sp
                )
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Category & State Filter Chips
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            items(elementFilterOptions, key = { it.id }) { option ->
                val isSelected = selectedFilter == option
                val chipPalette = if (option is ElementFilter.ByKind) {
                    categoryPalette(option.kind, isDarkTheme)
                } else {
                    null
                }

                FilterChip(
                    selected = isSelected,
                    onClick = { onFilterSelected(option) },
                    label = {
                        Text(
                            text = option.label(language),
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    colors = if (chipPalette != null) {
                        FilterChipDefaults.filterChipColors(
                            selectedContainerColor = chipPalette.container,
                            selectedLabelColor = chipPalette.accent,
                        )
                    } else {
                        FilterChipDefaults.filterChipColors()
                    },
                    border = if (isSelected && chipPalette != null) {
                        BorderStroke(1.dp, chipPalette.border)
                    } else {
                        FilterChipDefaults.filterChipBorder(enabled = true, selected = isSelected)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Elements List or Empty State
        if (filteredElements.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = strings.noElementsFound,
                    style = MaterialTheme.typography.bodyLarge,
                    color = colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredElements, key = { it.atomicNumber }) { element ->
                    ElementCard(
                        element = element,
                        isDarkTheme = isDarkTheme,
                        language = language,
                        isSelected = selectedAtomicNumber == element.atomicNumber,
                        onClick = { atomicNumber ->
                            focusManager.clearFocus()
                            onElementClick(atomicNumber)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ElementCard(
    element: Element,
    isDarkTheme: Boolean,
    language: AppLanguage,
    isSelected: Boolean = false,
    onClick: (Int) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val palette = categoryPalette(element.kind, isDarkTheme)
    val strings = language.strings()
    val cardContainer = if (isSelected) {
        palette.container
    } else {
        colorScheme.background
    }

    Card(
        onClick = { onClick(element.atomicNumber) },
        colors = CardDefaults.cardColors(containerColor = cardContainer),
        shape = RoundedCornerShape(16.dp),
        border = if (isSelected) BorderStroke(1.dp, palette.border) else null,
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(
                        color = palette.container,
                        shape = RoundedCornerShape(14.dp)
                    )
                    .border(
                        border = BorderStroke(1.dp, palette.border),
                        shape = RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = language.formatDigits(element.atomicNumber.toString()),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(start = 6.dp, top = 4.dp),
                    color = palette.accent.copy(alpha = 0.85f)
                )
                Text(
                    text = element.symbol,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.accent
                )
            }

            Spacer(modifier = Modifier.width(24.dp))

            Column {
                Text(
                    text = element.localizedName(language),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium,
                    color = colorScheme.onBackground
                )
                Text(
                    text = strings.kindLabel(element.kind),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
