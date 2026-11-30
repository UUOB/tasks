package app.uuob.tasks

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.runtime.remember
import app.uuob.kit.AppInfo
import app.uuob.kit.AppTheme
import app.uuob.kit.Colors
import app.uuob.kit.Gate
import app.uuob.kit.Uuob
import app.uuob.kit.UuobAlerts

/** Who Tasks is, for UUOB and its connect screen. */
val tasksApp = AppInfo(
  id = "tasks",
  name = "Tasks",
  noun = "tasks",
  icon = Icons.Rounded.Checklist,
  color = Colors.of("blue"),
  version = BuildConfig.VERSION_NAME,
)

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    enableEdgeToEdge()
    super.onCreate(savedInstanceState)
    // Alerts are Tasks' own notifications; Android 13+ shows them only once allowed.
    UuobAlerts.askPermission(this)
    Uuob.init(applicationContext, tasksApp)
    setContent {
      AppTheme(tasksApp.color) {
        val model = remember { TasksModel(applicationContext) }
        Gate { TasksScreen(model) }
      }
    }
  }
}

/** UUOB handing over an alert when it is due, shown as Tasks' own notification (only from UUOB). */
class AlertReceiver : BroadcastReceiver() {
  override fun onReceive(ctx: Context, intent: Intent) = UuobAlerts.show(ctx, intent, R.drawable.ic_notify, MainActivity::class.java)
}
