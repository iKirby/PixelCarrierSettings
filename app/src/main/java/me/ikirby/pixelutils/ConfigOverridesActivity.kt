package me.ikirby.pixelutils

import android.app.Activity
import android.app.ActivityManager
import android.app.IActivityManager
import android.app.UiAutomationConnection
import android.content.ComponentName
import android.os.Bundle
import android.os.PersistableBundle
import android.os.ServiceManager
import android.telephony.CarrierConfigManager
import android.view.MenuItem
import android.widget.Toast
import eu.darken.porter.sdk.Porter
import me.ikirby.pixelutils.databinding.ActivityConfigOverridesBinding

class ConfigOverridesActivity : Activity() {

    private lateinit var binding: ActivityConfigOverridesBinding

    private var subId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityConfigOverridesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        subId = intent.getIntExtra("subId", 0)
        title = intent.getStringExtra("displayName") ?: ""
        actionBar?.setDisplayHomeAsUpEnabled(true)

        binding.btnOverrideVoLTE.setOnClickListener { overrideVoLTE() }
        binding.btnOverrideVoNR.setOnClickListener { overrideVoNR() }
        binding.btnOverrideNRMode.setOnClickListener { overrideNRMode() }
        binding.btnOverrideWFC.setOnClickListener { overrideWFC() }
        binding.btnOverride5GSignalThreshold.setOnClickListener { override5GSignalThreshold() }
        binding.btnResetConfig.setOnClickListener { resetConfig() }
        binding.btnSignalInflate.setOnClickListener { overrideSignalInflate() }
        binding.btnShowIMSStatus.setOnClickListener { overrideShowIMSStatus() }
        binding.btnShow4G.setOnClickListener { overrideShow4G() }
        binding.btnEnableLTEPlus.setOnClickListener { overrideEnableLTEPlus() }
        binding.btnShowLTEPlusIcon.setOnClickListener { overrideShowLTEPlusIcon() }
    }

    override fun onMenuItemSelected(featureId: Int, item: MenuItem): Boolean {
        finish()
        return true
    }

    private fun showToast(resId: Int) {
        Toast.makeText(this, resId, Toast.LENGTH_SHORT).show()
    }

    private fun overrideConfig(overrides: PersistableBundle?) {
        val porterConnection = Porter.connection.value
        if (porterConnection == null) {
            finish()
            return
        }
        val ams = IActivityManager.Stub.asInterface(
            porterConnection.wrap(ServiceManager.getService(ACTIVITY_SERVICE))
        )
        val args = Bundle().apply {
            putInt("subId", subId)
            putParcelable("overrides", overrides)
            putBoolean("persistent", false)
        }
        ams.startInstrumentation(
            ComponentName(this, InstrumentationHelper::class.java),
            null,
            ActivityManager.INSTR_FLAG_NO_RESTART,
            args,
            null,
            UiAutomationConnection(),
            0,
            null
        )
        if (overrides == null) {
            showToast(R.string.config_reset)
        } else {
            showToast(R.string.config_updated)
        }
    }

    private fun resetConfig() {
        overrideConfig(null)
    }

    private fun overrideVoLTE() {
        val overrides = PersistableBundle().apply {
            putBoolean(CarrierConfigManager.KEY_CARRIER_VOLTE_AVAILABLE_BOOL, true)
        }
        overrideConfig(overrides)
    }

    private fun overrideShowIMSStatus() {
        val overrides = PersistableBundle().apply {
            putBoolean(CarrierConfigManager.KEY_SHOW_IMS_REGISTRATION_STATUS_BOOL, true)
        }
        overrideConfig(overrides)
    }

    private fun overrideVoNR() {
        val overrides = PersistableBundle().apply {
            putBoolean(CarrierConfigManager.KEY_VONR_ENABLED_BOOL, true)
            putBoolean(CarrierConfigManager.KEY_VONR_SETTING_VISIBILITY_BOOL, true)
        }
        overrideConfig(overrides)
    }

    private fun overrideNRMode() {
        val overrides = PersistableBundle().apply {
            putIntArray(
                CarrierConfigManager.KEY_CARRIER_NR_AVAILABILITIES_INT_ARRAY,
                intArrayOf(
                    CarrierConfigManager.CARRIER_NR_AVAILABILITY_NSA,
                    CarrierConfigManager.CARRIER_NR_AVAILABILITY_SA
                )
            )
        }
        overrideConfig(overrides)
    }

    private fun overrideWFC() {
        val overrides = PersistableBundle().apply {
            putBoolean(CarrierConfigManager.KEY_CARRIER_WFC_IMS_AVAILABLE_BOOL, true)
            putBoolean(CarrierConfigManager.KEY_CARRIER_WFC_SUPPORTS_WIFI_ONLY_BOOL, true)
            putBoolean(CarrierConfigManager.KEY_CARRIER_DEFAULT_WFC_IMS_ROAMING_ENABLED_BOOL, true)
            putBoolean(CarrierConfigManager.KEY_EDITABLE_WFC_MODE_BOOL, true)
            putBoolean(CarrierConfigManager.KEY_EDITABLE_WFC_ROAMING_MODE_BOOL, true)
            putInt(CarrierConfigManager.KEY_WFC_SPN_FORMAT_IDX_INT, 4)
        }
        overrideConfig(overrides)
    }

    private fun override5GSignalThreshold() {
        val overrides = PersistableBundle().apply {
            putIntArray(
                CarrierConfigManager.KEY_5G_NR_SSRSRP_THRESHOLDS_INT_ARRAY,
                intArrayOf(-115, -105, -95, -85)
            )
        }
        overrideConfig(overrides)
    }

    private fun overrideSignalInflate() {
        val overrides = PersistableBundle().apply {
            putBoolean(CarrierConfigManager.KEY_INFLATE_SIGNAL_STRENGTH_BOOL, false)
        }
        overrideConfig(overrides)
    }

    private fun overrideShow4G() {
        val overrides = PersistableBundle().apply {
            putBoolean(CarrierConfigManager.KEY_SHOW_4G_FOR_LTE_DATA_ICON_BOOL, true)
        }
        overrideConfig(overrides)
    }

    private fun overrideEnableLTEPlus() {
        val overrides = PersistableBundle().apply {
            putBoolean(CarrierConfigManager.KEY_EDITABLE_ENHANCED_4G_LTE_BOOL, true)
            putBoolean(CarrierConfigManager.KEY_ENHANCED_4G_LTE_ON_BY_DEFAULT_BOOL, true)
            putBoolean(CarrierConfigManager.KEY_HIDE_ENHANCED_4G_LTE_BOOL, false)
        }
        overrideConfig(overrides)
    }

    private fun overrideShowLTEPlusIcon() {
        val overrides = PersistableBundle().apply {
            putBoolean(CarrierConfigManager.KEY_HIDE_LTE_PLUS_DATA_ICON_BOOL, false)
        }
        overrideConfig(overrides)
    }
}