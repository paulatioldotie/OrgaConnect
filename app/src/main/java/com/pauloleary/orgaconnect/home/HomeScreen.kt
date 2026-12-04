package com.pauloleary.orgaconnect.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.pauloleary.orgaconnect.R
import com.pauloleary.orgaconnect.dialog.LoginAlertDialog
import com.pauloleary.orgaconnect.ui.theme.OrgaConnectTheme
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreenRoot(navController: NavController){

    val viewModel = koinViewModel<HomeViewModel>()
    val state by remember { viewModel.state }

    HomeScreen(
        launchLearnMore = { viewModel.launchLearnMore(navController) },
        launchSignIn = { viewModel.launchSignIn(navController)},
        launchCreateAccount = { viewModel.launchCreateAccount(navController) },
        state,
    )

}

@Composable
fun HomeScreen(launchLearnMore: () -> Unit,
               launchSignIn: () -> Unit,
               launchCreateAccount: () -> Unit,
               state: HomeState) {

    var showErrorDialog by remember { mutableStateOf(state.showErrorDialog) }

    Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->

        Column(modifier = Modifier.fillMaxSize()
            .padding(paddingValues),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (showErrorDialog) {

                LoginAlertDialog(
                    showDialog = true,
                    dialogTitle = stringResource(R.string.sign_in),
                    confirmText = stringResource(R.string.ok),
                    message = stringResource(R.string.error_message),
                    onDismissRequest = {
                        showErrorDialog = false
                    }
                )

            }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RectangleShape)
            ) {
                Image(
                    painter = painterResource(R.drawable.orgaconnect_logo_transparent),
                    contentDescription = "Company Logo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize(0.7f) // Scales the logo to 70% of the circle size
                )
            }

            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {
                Text(
                    text = stringResource(R.string.home_screen_subtitle),
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                )
            }

            Spacer(modifier = Modifier.heightIn(20.dp))

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .clip(RectangleShape)
            ) {
                Image(
                    painter = painterResource(R.drawable.orgaconnect_logo),
                    contentDescription = "Company Logo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize(0.7f) // Scales the logo to 70% of the circle size
                )
            }

            Button(
                modifier = Modifier.fillMaxWidth()
                    .heightIn(50.dp)
                    .padding(horizontal = 20.dp),
                colors = ButtonColors( containerColor = MaterialTheme.colorScheme.primary ,
                    contentColor= Color.White ,disabledContainerColor= Color.Gray,
                    disabledContentColor = Color.White),
                onClick = {
                    launchSignIn()
                }
            ){
                Text(stringResource(R.string.sign_in))
            }

            Spacer(modifier = Modifier.heightIn(20.dp))

            Button(
                modifier = Modifier.fillMaxWidth()
                    .heightIn(50.dp)
                    .padding(horizontal = 20.dp),
                onClick = {
                    launchCreateAccount()
                }
            ){
                Text(stringResource(R.string.create_account))
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                stringResource(R.string.learn_more),
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.clickable{
                    launchLearnMore()
                }
            )

        }
    }


}

@Preview(showBackground = true)
@Composable
fun HomeScreenRootPreview() {
    OrgaConnectTheme {
        HomeScreenRoot(rememberNavController())
    }
}