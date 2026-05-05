// package com.myresto.app;

// import android.os.Bundle;
// import com.getcapacitor.BridgeActivity;
// import com.getcapacitor.Plugin;
// import com.getcapacitor.Bridge;
// import com.getcapacitor.PluginCall;
// import com.getcapacitor.annotation.CapacitorPlugin;
// import com.getcapacitor.PluginMethod;

// @CapacitorPlugin(name = "BackButton")
// public class MainActivity extends BridgeActivity {

//     @Override
//     public void onBackPressed() {
//         // Send event to JavaScript
//         getBridge().triggerWindowJSEvent("backbutton");

//         // DO NOT CALL super.onBackPressed();

//         // JS decide karega exit ya navigate
//     }
// }







// package com.myresto.app;

// import android.os.Bundle;

// import com.getcapacitor.BridgeActivity;
// import com.tapresto.printer.PosPrinterPlugin;

// public class MainActivity extends BridgeActivity {

//     @Override
//     protected void onCreate(Bundle savedInstanceState) {
//         super.onCreate(savedInstanceState);

//         // 🔥 REQUIRED
//         registerPlugin(PosPrinterPlugin.class);
//     }

//     @Override
//     public void onBackPressed() {
//         getBridge().triggerWindowJSEvent("backbutton");
//     }
// }



package com.myresto.app;
import android.graphics.Color;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //disable zoom
        getBridge().getWebView().getSettings().setBuiltInZoomControls(false);
        getBridge().getWebView().getSettings().setDisplayZoomControls(false);
        getBridge().getWebView().getSettings().setSupportZoom(false);

        // 🔥 THIS LINE FIXES BLACK STATUS BAR
        getBridge().getWebView().setBackgroundColor(Color.parseColor("#e60076"));
    }
}





























































































// package com.myresto.app;

// import android.os.Bundle;
// import com.getcapacitor.BridgeActivity;

// public class MainActivity extends BridgeActivity {
//     @Override
//     protected void onCreate(Bundle savedInstanceState) {
//         super.onCreate(savedInstanceState);
//         // Nothing else needed
//     }
// }
