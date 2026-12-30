package br.com.terrynew.peixetouch;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Path;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toast;

public class TapAccessibilityService extends AccessibilityService {
    public static final String ACTION_TAP = "br.com.terrynew.peixetouch.TAP";
    private BroadcastReceiver receiver;

    @Override public void onAccessibilityEvent(AccessibilityEvent event) { }
    @Override public void onInterrupt() { }

    @Override protected void onServiceConnected() {
        super.onServiceConnected();
        IntentFilter filter = new IntentFilter(ACTION_TAP);
        receiver = new BroadcastReceiver() {
            @Override public void onReceive(Context context, Intent intent) {
                int x = intent.getIntExtra("x", -1);
                int y = intent.getIntExtra("y", -1);
                int duration = intent.getIntExtra("duration", 80);
                if (x < 0 || y < 0) return;

                DisplayMetrics dm = new DisplayMetrics();
                WindowManager wm = (WindowManager) getSystemService(WINDOW_SERVICE);
                wm.getDefaultDisplay().getRealMetrics(dm);
                x = Math.max(0, Math.min(x, dm.widthPixels - 1));
                y = Math.max(0, Math.min(y, dm.heightPixels - 1));
                duration = Math.max(40, Math.min(duration, 1000));

                Path path = new Path();
                path.moveTo(x, y);
                GestureDescription.StrokeDescription stroke =
                    new GestureDescription.StrokeDescription(path, 0, duration);
                GestureDescription gesture =
                    new GestureDescription.Builder().addStroke(stroke).build();
                dispatchGesture(gesture, null, null);
            }
        };
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(receiver, filter, Context.RECEIVER_EXPORTED);
        } else {
            registerReceiver(receiver, filter);
        }
        Toast.makeText(this, "PeixeTouch ativo", Toast.LENGTH_SHORT).show();
    }

    @Override public void onDestroy() {
        if (receiver != null) {
            try { unregisterReceiver(receiver); } catch (Exception ignored) { }
        }
        super.onDestroy();
    }
}
