package intranet.newtonhouse

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// Hilt needs this class to start. It is registered in AndroidManifest.xml.
@HiltAndroidApp
class NewtonHouseApp : Application()
