package com.rotbartxczm.gogogo;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.InputType;

import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;

import com.rotbartxczm.utils.GoUtils;
import com.rotbartxczm.utils.MapSdk;

import java.util.Objects;

public class FragmentSettings extends PreferenceFragmentCompat {

    // Set a non-empty decimal EditTextPreference
    private void setupDecimalEditTextPreference(EditTextPreference preference) {
        if (preference != null) {
            preference.setSummaryProvider((Preference.SummaryProvider<EditTextPreference>) pref ->
                    getResources().getString(R.string.setting_current_value) + pref.getText());
            preference.setOnBindEditTextListener(editText -> {
                editText.setInputType(InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_CLASS_NUMBER);
                editText.setSelection(editText.length());
            });
            preference.setOnPreferenceChangeListener((pref, newValue) -> {
                if (newValue.toString().trim().isEmpty()) {
                    GoUtils.DisplayToast(this.getContext(), getResources().getString(R.string.app_error_input_null));
                    return false;
                }
                return true;
            });
        }
    }

    private void setupApiKeyPreference() {
        EditTextPreference pfKey = findPreference(MapSdk.PREF_BAIDU_API_KEY);
        if (pfKey != null) {
            pfKey.setSummaryProvider((Preference.SummaryProvider<EditTextPreference>) pref -> {
                String key = pref.getText();
                if (key == null || key.trim().isEmpty()) {
                    return getResources().getString(R.string.setting_baidu_api_key_empty);
                }
                return getResources().getString(R.string.setting_baidu_api_key_set);
            });
            pfKey.setOnBindEditTextListener(editText -> {
                editText.setSingleLine(true);
                editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                editText.setSelection(editText.length());
            });
            pfKey.setOnPreferenceChangeListener((preference, newValue) -> {
                GoUtils.DisplayToast(this.getContext(), getResources().getString(R.string.setting_baidu_api_key_restart));
                return true;
            });
        }

        Preference pfKeyInfo = findPreference("setting_baidu_key_info");
        if (pfKeyInfo != null) {
            final Context ctx = requireContext();
            final String info = MapSdk.getKeyRegistrationInfo(ctx);
            pfKeyInfo.setSummary(info);
            pfKeyInfo.setOnPreferenceClickListener(preference -> {
                ClipboardManager cm = (ClipboardManager) ctx.getSystemService(Context.CLIPBOARD_SERVICE);
                if (cm != null) {
                    cm.setPrimaryClip(ClipData.newPlainText("BaiduAKInfo", info));
                    GoUtils.DisplayToast(ctx, getResources().getString(R.string.setting_baidu_key_info_copied));
                }
                return true;
            });
        }
    }

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        // Load the preferences from an XML resource
        addPreferencesFromResource(R.xml.preferences_main);

        // 设置版本号
        String verName;
        verName = GoUtils.getVersionName(FragmentSettings.this.getContext());
        Preference pfVersion = findPreference("setting_version");
        if (pfVersion != null) {
            pfVersion.setSummary(verName);
        }

        ListPreference pfJoystick = findPreference("setting_joystick_type");
        if (pfJoystick != null) {
            // 使用自定义 SummaryProvider
            pfJoystick.setSummaryProvider((Preference.SummaryProvider<ListPreference>) preference -> getResources().getString(R.string.setting_current_value) + Objects.requireNonNull(preference.getEntry()));
            pfJoystick.setOnPreferenceChangeListener((preference, newValue) -> newValue.toString().trim().length() != 0);
        }

        EditTextPreference pfWalk = findPreference("setting_walk");
        setupDecimalEditTextPreference(pfWalk);

        EditTextPreference pfRun = findPreference("setting_run");
        setupDecimalEditTextPreference(pfRun);

        EditTextPreference pfBike = findPreference("setting_bike");
        setupDecimalEditTextPreference(pfBike);

        EditTextPreference pfAltitude = findPreference("setting_altitude");
        setupDecimalEditTextPreference(pfAltitude);

        // 百度地图 AK 设置
        setupApiKeyPreference();

        EditTextPreference pfPosHisValid = findPreference("setting_pos_history");
        setupDecimalEditTextPreference(pfPosHisValid);

        EditTextPreference pfLatOffset = findPreference("setting_lat_max_offset");
        setupDecimalEditTextPreference(pfLatOffset);

        EditTextPreference pfLonOffset = findPreference("setting_lon_max_offset");
        setupDecimalEditTextPreference(pfLonOffset);
    }
}
