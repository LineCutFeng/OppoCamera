package com.coui.appcompat.baseview.delegate;

import android.view.MenuItem;
import androidx.appcompat.app.ActionBar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.baseview.base.COUIBaseActivity;
import com.coui.appcompat.baseview.util.FoldSettingsHelper;
import com.coui.appcompat.baseview.util.SystemBarUtil;
import com.coui.appcompat.theme.COUIThemeOverlay;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ActivityDelegate.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002#$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0002¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018J+\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u00102\u0006\u0010\u001d\u001a\u00020\u001e¢\u0006\u0002\u0010\u001fJ\u001b\u0010 \u001a\u00020\u00142\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X.¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/coui/appcompat/baseview/delegate/ActivityDelegate;", "", "activity", "Lcom/coui/appcompat/baseview/base/COUIBaseActivity;", "(Lcom/coui/appcompat/baseview/base/COUIBaseActivity;)V", "observer", "Lcom/coui/appcompat/baseview/delegate/ActivityDelegate$FoldModeObserver;", "permissionNotGrantedList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "permissionRationaleList", "permissionRequestList", "checkAndRequestPermissions", "", "permissionArray", "", "([Ljava/lang/String;)Z", "checkPermissionRationale", "onCreate", "", "onDestroy", "onOptionsItemSelected", MapController.ITEM_LAYER_TAG, "Landroid/view/MenuItem;", "onRequestPermissionsResult", "requestCode", "", "permissions", "grantResults", "", "(I[Ljava/lang/String;[I)V", "requestPermissions", "([Ljava/lang/String;)V", "showPermissionRationale", "Companion", "FoldModeObserver", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityDelegate.kt\ncom/coui/appcompat/baseview/delegate/ActivityDelegate\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n37#2,2:201\n1855#3,2:203\n1855#3,2:205\n*S KotlinDebug\n*F\n+ 1 ActivityDelegate.kt\ncom/coui/appcompat/baseview/delegate/ActivityDelegate\n*L\n87#1:201,2\n101#1:203,2\n118#1:205,2\n*E\n"})
/* loaded from: classes5.dex */
public final class ActivityDelegate {
    public static final Companion Companion = new Companion(null);
    public static final int REQUEST_PERMISSION_CODE = 1000;
    private final COUIBaseActivity activity;
    private FoldModeObserver observer;
    private final ArrayList<String> permissionNotGrantedList = new ArrayList<>();
    private final ArrayList<String> permissionRequestList = new ArrayList<>();
    private final ArrayList<String> permissionRationaleList = new ArrayList<>();

    /* compiled from: ActivityDelegate.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/coui/appcompat/baseview/delegate/ActivityDelegate$Companion;", "", "()V", "REQUEST_PERMISSION_CODE", "", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: ActivityDelegate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/coui/appcompat/baseview/delegate/ActivityDelegate$FoldModeObserver;", "Lcom/coui/appcompat/baseview/util/FoldSettingsHelper$FoldSettingsObserver;", "activity", "Lcom/coui/appcompat/baseview/base/COUIBaseActivity;", "(Lcom/coui/appcompat/baseview/base/COUIBaseActivity;)V", "reference", "Ljava/lang/ref/WeakReference;", "observe", "", "foldStatus", "", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class FoldModeObserver implements FoldSettingsHelper.FoldSettingsObserver {
        private final WeakReference<COUIBaseActivity> reference;

        public FoldModeObserver(COUIBaseActivity cOUIBaseActivity) {
            Intrinsics.checkNotNullParameter(cOUIBaseActivity, "activity");
            this.reference = new WeakReference<>(cOUIBaseActivity);
        }

        @Override // com.coui.appcompat.baseview.util.FoldSettingsHelper.FoldSettingsObserver
        public void observe(int i) {
            COUIBaseActivity cOUIBaseActivity = this.reference.get();
            if (cOUIBaseActivity != null) {
                cOUIBaseActivity.setRequestedOrientation(cOUIBaseActivity.getOrientation(i));
                cOUIBaseActivity.onFoldModeChange(i);
            }
        }
    }

    public ActivityDelegate(COUIBaseActivity cOUIBaseActivity) {
        Intrinsics.checkNotNullParameter(cOUIBaseActivity, "activity");
        this.activity = cOUIBaseActivity;
    }

    private final boolean checkAndRequestPermissions(String[] strArr) {
        for (String str : ArraysKt.toList(strArr)) {
            if (ContextCompat.checkSelfPermission(this.activity, str) == -1) {
                this.permissionNotGrantedList.add(str);
            }
        }
        return this.permissionNotGrantedList.isEmpty();
    }

    private final boolean checkPermissionRationale() {
        for (String str : CollectionsKt.toList(this.permissionNotGrantedList)) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this.activity, str)) {
                this.permissionRationaleList.add(str);
            } else {
                this.permissionRequestList.add(str);
            }
        }
        return this.permissionRequestList.isEmpty();
    }

    private final void showPermissionRationale() {
        this.activity.showPermissionRationale(this.permissionRationaleList);
    }

    public final void onCreate() {
        int statusType = this.activity.getStatusType();
        if (statusType == 0) {
            SystemBarUtil.setStatusBarTransparentAndBlackFont(this.activity);
            ActionBar supportActionBar = this.activity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setDisplayHomeAsUpEnabled(this.activity.isHomeAsUpEnabled());
            }
        } else if (statusType == 1) {
            WindowCompat.setDecorFitsSystemWindows(this.activity.getWindow(), false);
            this.activity.getWindow().setStatusBarColor(0);
        }
        COUIThemeOverlay.getInstance().applyThemeOverlays(this.activity);
        if (this.activity.getNeedFoldObserver()) {
            FoldSettingsHelper foldSettingsHelper = FoldSettingsHelper.INSTANCE;
            foldSettingsHelper.init(this.activity);
            if (foldSettingsHelper.isSupportFoldScreen()) {
                COUIBaseActivity cOUIBaseActivity = this.activity;
                cOUIBaseActivity.setRequestedOrientation(cOUIBaseActivity.getOrientation(foldSettingsHelper.getFoldStatus()));
                FoldModeObserver foldModeObserver = new FoldModeObserver(this.activity);
                this.observer = foldModeObserver;
                foldSettingsHelper.registerFoldObserver(foldModeObserver);
            }
        }
    }

    public final void onDestroy() {
        if (this.activity.getNeedFoldObserver()) {
            FoldSettingsHelper foldSettingsHelper = FoldSettingsHelper.INSTANCE;
            if (foldSettingsHelper.isSupportFoldScreen()) {
                FoldModeObserver foldModeObserver = this.observer;
                if (foldModeObserver == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("observer");
                    foldModeObserver = null;
                }
                foldSettingsHelper.unregisterFoldObserver(foldModeObserver);
            }
        }
    }

    public final void onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (menuItem.getItemId() == 16908332) {
            this.activity.finish();
        }
    }

    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        if (i == 1000) {
            if (iArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                ArrayList<String> arrayList = new ArrayList<>();
                ArrayList<String> arrayList2 = new ArrayList<>();
                int length = strArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    if (iArr[i2] == 0) {
                        arrayList.add(strArr[i2]);
                    } else {
                        arrayList2.add(strArr[i2]);
                    }
                }
                this.activity.permissionsGranted(arrayList);
                this.activity.permissionsNotGranted(arrayList2);
            }
        }
        showPermissionRationale();
    }

    public final void requestPermissions(String[] strArr) {
        boolean z;
        boolean z2 = true;
        if (strArr != null) {
            if (strArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = false;
            }
        }
        if (!z2 && this.activity.shouldRequestPermission()) {
            if (checkAndRequestPermissions(strArr)) {
                this.activity.permissionAllGranted();
            } else if (checkPermissionRationale()) {
                showPermissionRationale();
            } else {
                ActivityCompat.requestPermissions(this.activity, (String[]) this.permissionRequestList.toArray(new String[0]), 1000);
            }
        }
    }
}
