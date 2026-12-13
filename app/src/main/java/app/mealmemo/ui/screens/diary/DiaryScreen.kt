package app.mealmemo.ui.screens.diary

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import app.mealmemo.R
import app.mealmemo.ui.theme.MealMemoTheme

/** Placeholder id used until the diary shows real entries from the database. */
private const val SAMPLE_ENTRY_ID = 1L

@Composable
internal fun DiaryScreen(
    onEntryClick: (entryId: Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.diary_title),
            style = MaterialTheme.typography.headlineMedium,
        )

        Button(onClick = { onEntryClick(SAMPLE_ENTRY_ID) }) {
            Text(text = stringResource(R.string.diary_open_sample_entry))
        }
    }
}

@Preview(name = "Light", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun DiaryScreenPreview() {
    MealMemoTheme {
        Surface {
            DiaryScreen(onEntryClick = {})
        }
    }
}
