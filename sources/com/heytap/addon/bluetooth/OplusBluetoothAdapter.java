package com.heytap.addon.bluetooth;

import android.text.TextUtils;
import android.util.Log;
import com.heytap.addon.utils.VersionUtils;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;

/* loaded from: classes6.dex */
public class OplusBluetoothAdapter {
    private static final String TAG = "OplusBluetoothAdapter";
    private static OplusBluetoothAdapter sInstance;
    private android.bluetooth.OplusBluetoothAdapter mBlueToothAdapter;

    private OplusBluetoothAdapter() {
    }

    public static OplusBluetoothAdapter getOplusBluetoothAdapter() {
        if (sInstance == null) {
            synchronized (OplusBluetoothAdapter.class) {
                if (sInstance == null) {
                    if (VersionUtils.greaterOrEqualsToR()) {
                        sInstance = new OplusBluetoothAdapter(android.bluetooth.OplusBluetoothAdapter.getOplusBluetoothAdapter());
                    } else {
                        sInstance = new OplusBluetoothAdapter();
                    }
                }
            }
        }
        return sInstance;
    }

    public int getBluetoothConnectionCount() {
        try {
        } catch (Exception e) {
            Log.e(TAG, "getBluetoothConnectionCount: ", e);
        }
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mBlueToothAdapter.getBluetoothConnectionCount();
        }
        String str = (String) Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getMethod("get", String.class).invoke(null, "oppo.bt.conn.count");
        if (!TextUtils.isEmpty(str)) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    private OplusBluetoothAdapter(android.bluetooth.OplusBluetoothAdapter oplusBluetoothAdapter) {
        this.mBlueToothAdapter = oplusBluetoothAdapter;
    }
}
