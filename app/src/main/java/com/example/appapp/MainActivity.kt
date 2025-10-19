package com.example.appapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appapp.ui.theme.AppAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    UserProfileQuestionnaire()
                }
            }
        }
    }
}

private const val MALE = "male"
private const val FEMALE = "female"

@Composable
fun UserProfileQuestionnaire() {
    var name by rememberSaveable { mutableStateOf("") }
    var age by rememberSaveable { mutableStateOf("") }
    var gender by rememberSaveable { mutableStateOf("") }
    var subscribed by rememberSaveable { mutableStateOf(false) }
    var showSummary by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.avatar_placeholder),
            contentDescription = "Аватар",
            modifier = Modifier.size(120.dp)
        )

        Row {
            TextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(stringResource(R.string.name)) },
                modifier = Modifier.fillMaxWidth()
            )
        }

        Column {
            TextField(
                value = age,
                onValueChange = { age = it },
                label = { Text(stringResource(R.string.age)) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        }

        Row {
            RadioButton(
                selected = gender == stringResource(R.string.male),
                onClick = { gender = MALE }
            )
            Text(stringResource(R.string.male))
            RadioButton(
                selected = gender == stringResource(R.string.female),
                onClick = { gender = FEMALE }
            )
            Text(stringResource(R.string.female))
        }

        Row {
            Checkbox(checked = subscribed, onCheckedChange = { subscribed = it })
            Text(stringResource(R.string.subscribe))
        }

        Button(
            onClick = { showSummary = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.submit))
        }

        if (showSummary) {
            Text(stringResource(R.string.summary))
            Text(stringResource(R.string.name_summary, name))
            Text(stringResource(R.string.age_summary, age))
            Text(stringResource(R.string.gender_summary, gender))
            Text(stringResource(R.string.subscribe_summary,
                if (subscribed){
                    stringResource(R.string.yes)
                }
                else
                {
                    stringResource(R.string.yes)
                }
            )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserProfileQuestionnairePreview() {
    AppAppTheme {
        UserProfileQuestionnaire()
    }
}
