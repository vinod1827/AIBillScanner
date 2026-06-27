package com.example.aibillscanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.runtime.remember
import com.example.aibillscanner.navigation.Route
import com.example.aibillscanner.ui.screens.DashboardScreen
import com.example.aibillscanner.ui.screens.ReceiptDetailScreen
import com.example.aibillscanner.ui.screens.ScanScreen
import com.example.aibillscanner.ui.theme.AIBillScannerTheme
import com.example.aibillscanner.ui.viewmodels.factory.DashboardViewModelFactory
import com.example.aibillscanner.ui.viewmodels.factory.DetailViewModelFactory
import com.example.aibillscanner.ui.viewmodels.factory.ScanViewModelFactory

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val app = context.applicationContext as AIBillScannerApp
            val receiptDao = app.database.receiptDao()

            AIBillScannerTheme {
                val backstack = rememberNavBackStack(Route.Dashboard)
                val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>()
                
                NavDisplay(
                    backStack = backstack,
                    onBack = {
                        if (backstack.size > 1) {
                            backstack.removeAt(backstack.size - 1)
                        }
                    },
                    sceneStrategy = listDetailStrategy,
                    entryProvider = entryProvider {
                        entry<Route.Dashboard>(
                            metadata = ListDetailSceneStrategy.listPane(
                                detailPlaceholder = {
                                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        Text("Select a receipt to view details")
                                    }
                                }
                            )
                        ) {
                            DashboardScreen(
                                onNavigateToScan = {
                                    backstack.add(Route.Scan)
                                },
                                onNavigateToDetail = { id ->
                                    backstack.add(Route.ReceiptDetail(id))
                                },
                                viewModel = viewModel(factory = DashboardViewModelFactory(receiptDao))
                            )
                        }
                        entry<Route.Scan> {
                            ScanScreen(
                                onScanSuccess = { id ->
                                    backstack.removeAt(backstack.size - 1)
                                    backstack.add(Route.ReceiptDetail(id))
                                },
                                viewModel = viewModel(factory = ScanViewModelFactory(receiptDao))
                            )
                        }
                        entry<Route.ReceiptDetail>(
                            metadata = ListDetailSceneStrategy.detailPane()
                        ) { key ->
                            ReceiptDetailScreen(
                                viewModel = viewModel(
                                    key = "detail_${key.receiptId}",
                                    factory = DetailViewModelFactory(receiptDao, key.receiptId)
                                )
                            )
                        }
                    },
                    entryDecorators = listOf(
                        rememberSaveableStateHolderNavEntryDecorator(),
                        rememberViewModelStoreNavEntryDecorator()
                    ),
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
