package com.githubcommitsapp.presentation.input

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.fastForEach
import com.githubcommitsapp.R
import com.githubcommitsapp.presentation.list.FilterType

@Preview(showBackground = true)
@Composable
fun GithubOwnerRepoInputField(
    modifier: Modifier = Modifier,
    value: String = "Hello",
    onValueChange: (String) -> Unit = {},
    label: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Default
) {
    var isFocused by remember { mutableStateOf(false) }
    val borderColor = if (isFocused) Color.Black else Color.Black.copy(
        alpha = 0.2f
    )
    TextField(
        modifier = modifier
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(16.dp)
            )
            .onFocusChanged { focusState -> isFocused = focusState.isFocused },
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        label = {
            if (!label.isNullOrBlank()) {
                Text(text = label)
            }
        },
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = keyboardType,
            imeAction = imeAction
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            errorContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )
    )
}

@Preview(showBackground = true)
@Composable
fun GithubAppButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Button(
        modifier = modifier,
        onClick = onClick,
        content = {
            Text(
                text = "Get Commits",
                color = Color.White
            )
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black
        )
    )
}

@Preview(showBackground = true)
@Composable
fun GithubAppImageButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val shape = RoundedCornerShape(size = 8.dp)
    Icon(
        painter = painterResource(R.drawable.ic_back_arrow_black_7_12_pixel),
        contentDescription = "Back Icon",
        modifier = modifier
            .size(size = 30.dp)
            .background(
                color = Color.White.copy(alpha = 0.5f),
                shape = shape
            )
            .shadow(
                elevation = 1.dp,
                shape = shape,
                spotColor = Color.Black.copy(
                    alpha = 0.4f
                )
            )
            .padding(vertical = 8.dp)
            .padding(start = 8.dp, end = 9.dp)
            .clip(shape = shape)
            .clickable(onClick = onClick)
    )
}

@Preview(showBackground = true)
@Composable
fun GithubAppTopBar(
    modifier: Modifier = Modifier,
    headline: String? = "Commits",
    onStartNavClick: () -> Unit = {},
    value: String = "",
    onValueChange: (String) -> Unit = {},
    selectedFilterType: FilterType = FilterType.SHA,
    filterTypes: List<FilterType> = FilterType.entries.toList(),
    onFilterChange: (FilterType) -> Unit = {}
) {
    var showSearchContent by remember { mutableStateOf(false) }
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(all = 16.dp)
            .animateContentSize()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            GithubAppImageButton(
                onClick = onStartNavClick,
                modifier = Modifier
            )
            if (!headline.isNullOrBlank()) {
                Text(
                    text = headline,
                    fontWeight = FontWeight(700),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f)
                )
            }
            IconButton(
                modifier = Modifier.size(40.dp),
                onClick = { showSearchContent = !showSearchContent },
                content = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search"
                    )
                }
            )
        }
        if (showSearchContent) {
            GithubOwnerRepoInputField(
                modifier = Modifier.fillMaxWidth(),
                label = "Search with...",
                value = value,
                onValueChange = onValueChange
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                val filterShape = RoundedCornerShape(40.dp)
                filterTypes.fastForEach { filter ->
                    val textBorderColor = if (selectedFilterType == filter) Color.Black
                    else Color.Black.copy(alpha = 0.2f)
                    Text(
                        text = filter.toString(),
                        fontSize = 12.sp,
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = textBorderColor,
                                shape = filterShape
                            )
                            .clip(shape = filterShape)
                            .clickable { onFilterChange(filter) }
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}