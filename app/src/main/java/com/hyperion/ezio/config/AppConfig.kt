import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.hyperion.ezio.R
object AppConfig {
    @Composable
    fun getAppName () : String = stringResource(R.string.app_name)

}