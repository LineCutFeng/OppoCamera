package com.heytap.addon.telephony;

import android.content.Context;
import android.telephony.ColorOSTelephonyManager;
import android.telephony.PhoneStateListener;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusOSTelephonyManager {
    private ColorOSTelephonyManager mColorOSTelephonyManager;
    private android.telephony.OplusOSTelephonyManager mOplusOSTelephonyManager;

    private OplusOSTelephonyManager(android.telephony.OplusOSTelephonyManager oplusOSTelephonyManager) {
        this.mOplusOSTelephonyManager = oplusOSTelephonyManager;
    }

    public static OplusOSTelephonyManager getDefault(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return new OplusOSTelephonyManager(android.telephony.OplusOSTelephonyManager.getDefault(context));
        }
        return new OplusOSTelephonyManager(ColorOSTelephonyManager.getDefault(context));
    }

    public static int getSubState(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.telephony.OplusOSTelephonyManager.getSubState(i);
        }
        return ColorOSTelephonyManager.getSubState(i);
    }

    public static int oplusgetDefaultDataPhoneId(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.telephony.OplusOSTelephonyManager.oplusgetDefaultDataPhoneId(context);
        }
        return ColorOSTelephonyManager.colorgetDefaultDataPhoneId(context);
    }

    public static int oplusgetSlotId(Context context, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.telephony.OplusOSTelephonyManager.oplusgetSlotId(context, i);
        }
        return ColorOSTelephonyManager.colorgetSlotId(context, i);
    }

    public static int oplusgetSubId(Context context, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.telephony.OplusOSTelephonyManager.oplusgetSubId(context, i);
        }
        return ColorOSTelephonyManager.colorgetSubId(context, i);
    }

    public static void setDefaultApplication(String str, Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            android.telephony.OplusOSTelephonyManager.setDefaultApplication(str, context);
        } else {
            ColorOSTelephonyManager.setDefaultApplication(str, context);
        }
    }

    public int getCallStateGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.getCallStateGemini(i);
        }
        return this.mColorOSTelephonyManager.getCallStateGemini(i);
    }

    public String getIccCardTypeGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.getIccCardTypeGemini(i);
        }
        return this.mColorOSTelephonyManager.getIccCardTypeGemini(i);
    }

    public String getLine1NumberGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.getLine1NumberGemini(i);
        }
        return this.mColorOSTelephonyManager.getLine1NumberGemini(i);
    }

    public String getNetworkOperatorGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.getNetworkOperatorGemini(i);
        }
        return this.mColorOSTelephonyManager.getNetworkOperatorGemini(i);
    }

    public String getSimOperatorGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.getSimOperatorGemini(i);
        }
        return this.mColorOSTelephonyManager.getSimOperatorGemini(i);
    }

    public int getSimStateGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.getSimStateGemini(i);
        }
        return this.mColorOSTelephonyManager.getSimStateGemini(i);
    }

    public String getSubscriberIdGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.getSubscriberIdGemini(i);
        }
        return this.mColorOSTelephonyManager.getSubscriberIdGemini(i);
    }

    public String getVoiceMailNumberGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.getVoiceMailNumberGemini(i);
        }
        return this.mColorOSTelephonyManager.getVoiceMailNumberGemini(i);
    }

    public boolean handlePinMmiForSubscriber(int i, String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.handlePinMmiForSubscriber(i, str);
        }
        return this.mColorOSTelephonyManager.handlePinMmiForSubscriber(i, str);
    }

    public boolean hasIccCardGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.hasIccCardGemini(i);
        }
        return this.mColorOSTelephonyManager.hasIccCardGemini(i);
    }

    public boolean isDualLteSupportedByPlatform() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.isDualLteSupportedByPlatform();
        }
        return this.mColorOSTelephonyManager.isDualLteSupportedByPlatform();
    }

    public boolean isNetworkRoamingGemini(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.isNetworkRoamingGemini(i);
        }
        return this.mColorOSTelephonyManager.isNetworkRoamingGemini(i);
    }

    public Boolean isOplusHasSoftSimCard() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return Boolean.valueOf(this.mOplusOSTelephonyManager.isOplusHasSoftSimCard());
        }
        return Boolean.valueOf(this.mColorOSTelephonyManager.isColorHasSoftSimCard());
    }

    public boolean isOplusSingleSimCard() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.isOplusSingleSimCard();
        }
        return this.mColorOSTelephonyManager.isOppoSingleSimCard();
    }

    public void listenGemini(Context context, PhoneStateListener phoneStateListener, int i, int i2) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusOSTelephonyManager.listenGemini(context, phoneStateListener, i, i2);
        } else {
            this.mColorOSTelephonyManager.listenGemini(context, phoneStateListener, i, i2);
        }
    }

    public String oplusGetScAddressGemini(int i, int i2) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.oplusGetScAddressGemini(i, i2);
        }
        return this.mColorOSTelephonyManager.colorGetScAddressGemini(i, i2);
    }

    public int oplusGetSoftSimCardSlotId() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.oplusGetSoftSimCardSlotId();
        }
        return this.mColorOSTelephonyManager.colorGetSoftSimCardSlotId();
    }

    public boolean oplusIsQcomSubActive(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.oplusIsQcomSubActive(i);
        }
        return this.mColorOSTelephonyManager.colorIsQcomSubActive(i);
    }

    public boolean oplusIsVtEnabledByPlatform(Context context, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOSTelephonyManager.oplusIsVtEnabledByPlatform(context, i);
        }
        return this.mColorOSTelephonyManager.colorIsVtEnabledByPlatform(context, i);
    }

    public void oplusSetDataRoamingEnabled(int i, boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusOSTelephonyManager.oplusSetDataRoamingEnabled(i, z);
        } else {
            this.mColorOSTelephonyManager.colorSetDataRoamingEnabled(i, z);
        }
    }

    public void oplusSetScAddressGemini(int i, String str, int i2) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusOSTelephonyManager.oplusSetScAddressGemini(i, str, i2);
        } else {
            this.mColorOSTelephonyManager.colorSetScAddressGemini(i, str, i2);
        }
    }

    private OplusOSTelephonyManager(ColorOSTelephonyManager colorOSTelephonyManager) {
        this.mColorOSTelephonyManager = colorOSTelephonyManager;
    }
}
