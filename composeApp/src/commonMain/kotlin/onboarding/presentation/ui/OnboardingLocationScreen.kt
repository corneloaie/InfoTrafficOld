package onboarding.presentation.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import app.domain.AppRoutes
import app.presentation.AppIntent
import core.presentation.theme.InfoTrafficTheme
import core.presentation.theme.montserratFontFamily
import core.presentation.util.FillSpaceWithMinSize
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.ic_location_permission
import infotraffic.composeapp.generated.resources.onboarding_allow_button
import infotraffic.composeapp.generated.resources.onboarding_later_button
import infotraffic.composeapp.generated.resources.onboarding_location_description
import infotraffic.composeapp.generated.resources.onboarding_location_image
import infotraffic.composeapp.generated.resources.onboarding_location_title
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle
import onboarding.presentation.OnboardingEffect
import onboarding.presentation.OnboardingIntent.DenyLocationPermission
import onboarding.presentation.OnboardingIntent.RequestLocationPermission
import onboarding.presentation.OnboardingViewModel
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun OnboardingLocationScreen(
    onboardingViewModel: OnboardingViewModel,
    onAcceptIntent: (AppIntent) -> Unit
) {

    LaunchedEffect(onboardingViewModel) {
        onboardingViewModel.effect.collect { effect ->
            when (effect) {
                is OnboardingEffect.LocationPermissionAccepted -> onAcceptIntent(
                    AppIntent.NavigateToScreen(
                        AppRoutes.Login
                    )
                )

                is OnboardingEffect.LocationPermissionDenied -> onAcceptIntent(
                    AppIntent.NavigateToScreen(
                        AppRoutes.Login
                    )
                )
            }
        }
    }

    val state by onboardingViewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(state = rememberScrollState())
            .padding(InfoTrafficTheme.dimensions.size04),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(Res.drawable.ic_location_permission),
            contentDescription = stringResource(Res.string.onboarding_location_image)
        )
        Spacer(modifier = Modifier.padding(InfoTrafficTheme.dimensions.size02))

        Text(
            text = stringResource(Res.string.onboarding_location_title),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            fontFamily = montserratFontFamily
        )

        Spacer(modifier = Modifier.padding(InfoTrafficTheme.dimensions.size02))

        Text(
            text = stringResource(Res.string.onboarding_location_description),
            textAlign = TextAlign.Center,
        )

        FillSpaceWithMinSize(InfoTrafficTheme.dimensions.size12)

        Button(
            onClick = {
                onboardingViewModel.acceptIntent(
                    RequestLocationPermission
                )
            },
        ) {
            Text(
                modifier = Modifier.padding(horizontal = InfoTrafficTheme.dimensions.size08),
                text = stringResource(Res.string.onboarding_allow_button),
                fontWeight = FontWeight.Bold
            )
        }

        TextButton(
            onClick = {
                onboardingViewModel.acceptIntent(
                    DenyLocationPermission
                )
            },
        ) {
            Text(
                modifier = Modifier.padding(horizontal = InfoTrafficTheme.dimensions.size07),
                text = stringResource(Res.string.onboarding_later_button),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size02))
    }
}
