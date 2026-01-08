package com.coui.appcompat.baseview.base;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.baseview.delegate.ActivityConfig;
import com.coui.appcompat.baseview.delegate.ActivityDelegate;
import com.coui.appcompat.baseview.util.SystemBarUtil;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIBaseActivity.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H&J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0016H\u0014J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J-\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00102\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020$H\u0016¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u0016H\u0016J \u0010'\u001a\u00020\u00162\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\"0)j\b\u0012\u0004\u0012\u00020\"`*H\u0016J \u0010+\u001a\u00020\u00162\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\"0)j\b\u0012\u0004\u0012\u00020\"`*H\u0016J\u001b\u0010-\u001a\u00020\u00162\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\u0010/J\b\u00100\u001a\u00020\u0007H\u0016J \u00101\u001a\u00020\u00162\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\"0)j\b\u0012\u0004\u0012\u00020\"`*H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X.¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\t\u001a\u00020\u00078VX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u00063"}, d2 = {"Lcom/coui/appcompat/baseview/base/COUIBaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/coui/appcompat/baseview/delegate/ActivityConfig;", "()V", "activityDelegate", "Lcom/coui/appcompat/baseview/delegate/ActivityDelegate;", "isHomeAsUpEnabled", "", "()Z", "needFoldObserver", "getNeedFoldObserver", "statusBarView", "Landroid/view/View;", "getStatusBarView", "()Landroid/view/View;", "statusType", "", "getStatusType", "()I", "getOrientation", "foldStatus", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onFoldModeChange", "onOptionsItemSelected", MapController.ITEM_LAYER_TAG, "Landroid/view/MenuItem;", "onRequestPermissionsResult", "requestCode", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "permissionAllGranted", "permissionsGranted", "permissionGrantedList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "permissionsNotGranted", "permissionNotGrantedList", "requestRuntimePermissions", "permissionArray", "([Ljava/lang/String;)V", "shouldRequestPermission", "showPermissionRationale", "permissionRationaleList", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class COUIBaseActivity extends AppCompatActivity implements ActivityConfig {
    private ActivityDelegate activityDelegate;

    @Override // com.coui.appcompat.baseview.delegate.ActivityConfig
    public boolean getNeedFoldObserver() {
        return true;
    }

    public abstract int getOrientation(int i);

    public final View getStatusBarView() {
        return SystemBarUtil.getStatusBarView(this);
    }

    @Override // com.coui.appcompat.baseview.delegate.ActivityConfig
    public int getStatusType() {
        return 0;
    }

    @Override // com.coui.appcompat.baseview.delegate.ActivityConfig
    public boolean isHomeAsUpEnabled() {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityDelegate activityDelegate = new ActivityDelegate(this);
        this.activityDelegate = activityDelegate;
        activityDelegate.onCreate();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ActivityDelegate activityDelegate = this.activityDelegate;
        if (activityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityDelegate = null;
        }
        activityDelegate.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        ActivityDelegate activityDelegate = this.activityDelegate;
        if (activityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityDelegate = null;
        }
        activityDelegate.onOptionsItemSelected(menuItem);
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        ActivityDelegate activityDelegate = this.activityDelegate;
        if (activityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityDelegate = null;
        }
        activityDelegate.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void permissionsGranted(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "permissionGrantedList");
    }

    public void permissionsNotGranted(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "permissionNotGrantedList");
    }

    public final void requestRuntimePermissions(String[] strArr) {
        ActivityDelegate activityDelegate = this.activityDelegate;
        if (activityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityDelegate = null;
        }
        activityDelegate.requestPermissions(strArr);
    }

    public boolean shouldRequestPermission() {
        return false;
    }

    public void showPermissionRationale(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "permissionRationaleList");
    }

    public void permissionAllGranted() {
    }

    public void onFoldModeChange(int i) {
    }
}
