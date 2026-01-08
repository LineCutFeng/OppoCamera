package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.os.Parcelable;
import com.oplus.breakpad.SceneCrashInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class uc2 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10747a;
    public final /* synthetic */ Parcelable b;

    public /* synthetic */ uc2(Parcelable parcelable, int i) {
        this.f10747a = i;
        this.b = parcelable;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        String str;
        String str2;
        Long l;
        String str3;
        String str4;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Long l2;
        int i = this.f10747a;
        Parcelable parcelable = this.b;
        switch (i) {
            case 0:
                SceneCrashInfo sceneCrashInfo = (SceneCrashInfo) parcelable;
                Void r4 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                Integer num9 = null;
                if (sceneCrashInfo != null) {
                    str = sceneCrashInfo.getScene();
                } else {
                    str = null;
                }
                contentValues.put("scene", str);
                if (sceneCrashInfo != null) {
                    str2 = sceneCrashInfo.getCarriedMsg();
                } else {
                    str2 = null;
                }
                contentValues.put("carried_msg", str2);
                if (sceneCrashInfo != null) {
                    l = Long.valueOf(sceneCrashInfo.getCrashTime());
                } else {
                    l = null;
                }
                contentValues.put("crash_time", l);
                if (sceneCrashInfo != null) {
                    str3 = sceneCrashInfo.getBacktrace();
                } else {
                    str3 = null;
                }
                contentValues.put("backtrace", str3);
                if (sceneCrashInfo != null) {
                    str4 = sceneCrashInfo.getStrerror();
                } else {
                    str4 = null;
                }
                contentValues.put("strerror", str4);
                if (sceneCrashInfo != null) {
                    num = Integer.valueOf(sceneCrashInfo.getSi_signo());
                } else {
                    num = null;
                }
                contentValues.put("si_signo", num);
                if (sceneCrashInfo != null) {
                    num2 = Integer.valueOf(sceneCrashInfo.getSi_errno());
                } else {
                    num2 = null;
                }
                contentValues.put("si_errno", num2);
                if (sceneCrashInfo != null) {
                    num3 = Integer.valueOf(sceneCrashInfo.getSi_code());
                } else {
                    num3 = null;
                }
                contentValues.put("si_code", num3);
                if (sceneCrashInfo != null) {
                    num4 = Integer.valueOf(sceneCrashInfo.getSi_tid());
                } else {
                    num4 = null;
                }
                contentValues.put("si_tid", num4);
                if (sceneCrashInfo != null) {
                    num5 = Integer.valueOf(sceneCrashInfo.getSi_overrun());
                } else {
                    num5 = null;
                }
                contentValues.put("si_overrun", num5);
                if (sceneCrashInfo != null) {
                    num6 = Integer.valueOf(sceneCrashInfo.getSi_pid());
                } else {
                    num6 = null;
                }
                contentValues.put("si_pid", num6);
                if (sceneCrashInfo != null) {
                    num7 = Integer.valueOf(sceneCrashInfo.getSi_uid());
                } else {
                    num7 = null;
                }
                contentValues.put("si_uid", num7);
                if (sceneCrashInfo != null) {
                    num8 = Integer.valueOf(sceneCrashInfo.getSi_status());
                } else {
                    num8 = null;
                }
                contentValues.put("si_status", num8);
                if (sceneCrashInfo != null) {
                    l2 = Long.valueOf(sceneCrashInfo.getSi_band());
                } else {
                    l2 = null;
                }
                contentValues.put("si_band", l2);
                if (sceneCrashInfo != null) {
                    num9 = Integer.valueOf(sceneCrashInfo.getSi_fd());
                }
                contentValues.put("si_fd", num9);
                return contentValues;
            default:
                ContentValues contentValues2 = (ContentValues) parcelable;
                Void r42 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues2, "$it");
                return contentValues2;
        }
    }
}
