package pl.rewir.gra;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
    }

    /* Android 13+: zgoda na powiadomienia (bez niej nie widać powiadomienia usługi GPS w tle).
       Pytamy raz, dopiero gdy zgoda na lokalizację jest już rozstrzygnięta, żeby okna zgód nie nachodziły na siebie. */
    @Override
    protected void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT < 33) return;
        if (checkSelfPermission("android.permission.POST_NOTIFICATIONS") == PackageManager.PERMISSION_GRANTED) return;
        if (checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != PackageManager.PERMISSION_GRANTED
                && checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != PackageManager.PERMISSION_GRANTED) return;
        SharedPreferences sp = getSharedPreferences("rewir_native", Context.MODE_PRIVATE);
        if (sp.getBoolean("notifAsked", false)) return;
        sp.edit().putBoolean("notifAsked", true).apply();
        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 4411);
    }
}
