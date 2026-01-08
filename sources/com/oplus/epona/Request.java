package com.oplus.epona;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.mu4;
import com.oplus.aiunit.vision.o0c;
import com.oplus.aiunit.vision.s6j;
import com.oplus.aiunit.vision.xb7;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class Request implements Parcelable {
    private static final String CALLER_PACKAGE_NAME = "com.oplus.appplatform.CALLING_PACKAGE_NAME_KEY";
    public static final Parcelable.Creator<Request> CREATOR = new a();
    private final String mActionName;
    private final Bundle mBundle;
    private String mCallerPackageName;
    private final String mComponentName;
    private s6j mRouteData;

    /* loaded from: classes5.dex */
    public class a implements Parcelable.Creator<Request> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Request createFromParcel(Parcel parcel) {
            return new Request(parcel, null);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Request[] newArray(int i) {
            return new Request[i];
        }
    }

    public /* synthetic */ Request(Parcel parcel, a aVar) {
        this(parcel);
    }

    private boolean checkCallerPackageNameEmpty() {
        return TextUtils.isEmpty(this.mCallerPackageName);
    }

    private void setCallerPackageName() {
        String str;
        if (xb7.a() == null) {
            str = "";
        } else {
            str = xb7.a().getPackageName();
        }
        this.mCallerPackageName = str;
        this.mBundle.putString(CALLER_PACKAGE_NAME, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getActionName() {
        return this.mActionName;
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public String getCallerPackageName() {
        String substring;
        if (checkCallerPackageNameEmpty()) {
            Bundle bundle = this.mBundle;
            if (bundle != null) {
                this.mCallerPackageName = bundle.getString(CALLER_PACKAGE_NAME);
            }
            if (checkCallerPackageNameEmpty()) {
                int callingUid = Binder.getCallingUid();
                int callingPid = Binder.getCallingPid();
                Context a2 = xb7.a();
                String str = "";
                if (a2 != null) {
                    String[] packagesForUid = a2.getPackageManager().getPackagesForUid(callingUid);
                    if (packagesForUid == null || packagesForUid.length != 1) {
                        ActivityManager activityManager = (ActivityManager) a2.getSystemService("activity");
                        if (activityManager != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = activityManager.getRunningAppProcesses().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ActivityManager.RunningAppProcessInfo next = it.next();
                                try {
                                } catch (Exception e) {
                                    o0c.b("Epona->PackageUtils", "get processName form running app processes exception %s", e.getMessage());
                                }
                                if (next.pid == callingPid) {
                                    String[] strArr = next.pkgList;
                                    if (strArr == null || strArr.length == 0) {
                                        String str2 = next.processName;
                                        if (str2.contains(EventType.EventAssociationExtra.JOINT)) {
                                            substring = str2.substring(0, str2.indexOf(EventType.EventAssociationExtra.JOINT));
                                        } else {
                                            str = str2;
                                        }
                                    } else {
                                        substring = strArr[0];
                                    }
                                    str = substring;
                                }
                            }
                        }
                    } else {
                        str = packagesForUid[0];
                    }
                }
                this.mCallerPackageName = str;
            }
        }
        return this.mCallerPackageName;
    }

    public String getComponentName() {
        return this.mComponentName;
    }

    public s6j getRouteData() {
        return null;
    }

    public String toFullString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<QUERY> Calling package : [" + getCallerPackageName() + "]");
        sb.append("Component=");
        sb.append(this.mComponentName);
        sb.append(",Action=");
        sb.append(this.mActionName);
        for (String str : this.mBundle.keySet()) {
            mu4.c(sb, ",key：", str, ",value:");
            sb.append(this.mBundle.get(str));
        }
        return sb.toString();
    }

    @Override // java.lang.Object
    @NonNull
    public String toString() {
        return "CallerPackage:" + getCallerPackageName() + " ,componentName:" + this.mComponentName + " ,actionName:" + this.mActionName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mComponentName);
        parcel.writeString(this.mActionName);
        parcel.writeBundle(this.mBundle);
    }

    public /* synthetic */ Request(String str, String str2, Bundle bundle, s6j s6j, a aVar) {
        this(str, str2, bundle, s6j);
    }

    private Request(String str, String str2, Bundle bundle, s6j s6j) {
        this.mComponentName = str;
        this.mActionName = str2;
        this.mBundle = bundle;
        setCallerPackageName();
    }

    private Request(Parcel parcel) {
        this.mComponentName = parcel.readString();
        this.mActionName = parcel.readString();
        this.mBundle = parcel.readBundle(getClass().getClassLoader());
    }
}
