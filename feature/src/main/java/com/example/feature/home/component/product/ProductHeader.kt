package com.example.feature.home.component.product

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.feature.home.component.FilterBottomSheetContent
import com.example.feature.home.component.SortBottomSheetContent
import com.example.feature.home.home.HomeUiState
import com.example.feature.home.home.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductHeader(uiState: HomeUiState, viewModel: HomeViewModel = hiltViewModel()) {

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Ürünler",
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            fontSize = 16.sp,
                            color = Color.Gray
                        )
                    ) {
                        append("(Toplam ${uiState.data?.size} adet)")
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {

            val searchText = viewModel.searchQuery.collectAsState().value
            TextField(
                value = searchText,
                onValueChange = { viewModel.onSearchQueryChanged(it) },
                modifier = Modifier
                    .weight(1f)
                    .height(45.dp),
                placeholder = {
                    Text(
                        text = "Search Product",
                        style = TextStyle(
                            fontSize = 9.sp
                        ),color = Color.Black
                    )
                },
                leadingIcon = {
                    Icon(
                        modifier = Modifier.size(13.dp),
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon"
                    )
                },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    Color(0xFFF0F0F0),
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = Color(0xFFF0F0F0),
                    focusedContainerColor = Color(0xFFF0F0F0)
                ),
                shape = RoundedCornerShape(6.dp),
                textStyle = TextStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { viewModel.showBottomSheetFilter() },
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF0F0F0)),
                modifier = Modifier
                    .width(45.dp)
                    .height(25.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp)
            ) {
                Row(Modifier.align(Alignment.CenterVertically)) {
                    Icon(
                        modifier = Modifier.size(10.dp),
                        imageVector = Icons.Default.FilterAlt,
                        contentDescription = "Filter",
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(1.dp))
                    Text(
                        style = TextStyle(
                            fontSize = 9.sp
                        ), text = "Filter", color = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { viewModel.showBottomSheetShort() },
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF0F0F0)),
                modifier = Modifier
                    .width(45.dp)
                    .height(25.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp)
            ) {
                Icon(
                    modifier = Modifier.size(10.dp),
                    imageVector = Icons.Default.FilterList,
                    contentDescription = "Sort",
                    tint = Color.Black
                )
                Spacer(modifier = Modifier.width(1.dp))
                Text(
                    text = "Sort", color = Color.Black, style = TextStyle(
                        fontSize = 9.sp
                    )
                )
            }

            if (uiState.isFilterBottomSheetVisible) {
                ModalBottomSheet(
                    onDismissRequest = { viewModel.dismissBottomSheetFilter() },
                    sheetState = sheetState
                ) {
                    FilterBottomSheetContent(
                        categories = uiState.categories,
                        selectedCategory = uiState.selectedCategory,
                        onCategorySelected = viewModel::onCategorySelected,
                        onApply = {
                            viewModel.dismissBottomSheetFilter()
                        }
                    )
                }
            }

            if (uiState.isShortBottomSheetVisible) {
                ModalBottomSheet(
                    onDismissRequest = { viewModel.dismissBottomSheetShort() },
                    sheetState = sheetState
                ) {
                    SortBottomSheetContent(
                        sortOption = uiState.sortOption,
                        onSortOptionSelected = viewModel::onSortOptionSelected,
                        onApply = {

                            viewModel.dismissBottomSheetShort()
                        }
                    )
                }
            }
        }
    }
}