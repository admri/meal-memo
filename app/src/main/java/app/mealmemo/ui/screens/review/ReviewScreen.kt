package app.mealmemo.ui.screens.review

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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

/**
 * Shows the foods to check before saving.
 *
 * @param entryId id of the diary entry to edit, or `null` when creating a new entry.
 */
@Composable
internal fun ReviewScreen(
    entryId: Long?,
    modifier: Modifier = Modifier,
) {
    val subtitle = if (entryId == null) {
        stringResource(R.string.review_new_entry)
    } else {
        stringResource(R.string.review_editing_entry, entryId)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = stringResource(R.string.review_title),
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@Preview(name = "New entry", showBackground = true)
@Composable
private fun ReviewScreenNewEntryPreview() {
    MealMemoTheme {
        Surface {
            ReviewScreen(entryId = null)
        }
    }
}

@Preview(name = "Editing entry", showBackground = true)
@Composable
private fun ReviewScreenEditPreview() {
    MealMemoTheme {
        Surface {
            ReviewScreen(entryId = 1L)
        }
    }
}
