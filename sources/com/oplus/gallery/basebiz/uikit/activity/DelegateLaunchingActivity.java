package com.oplus.gallery.basebiz.uikit.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DelegateLaunchingActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/activity/DelegateLaunchingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDelegateLaunchingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegateLaunchingActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/DelegateLaunchingActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
/* loaded from: classes8.dex */
public final class DelegateLaunchingActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = (Intent) getIntent().getParcelableExtra("launchIntent");
        Bundle bundle2 = (Bundle) getIntent().getParcelableExtra("launchOptions");
        if (intent != null) {
            startActivity(intent, bundle2);
        }
        finish();
    }
}
