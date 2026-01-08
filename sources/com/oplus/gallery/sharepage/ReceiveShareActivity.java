package com.oplus.gallery.sharepage;

import android.content.ContentUris;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.interconnect.share.sdk.Share;
import com.oplus.interconnect.share.sdk.data.SharedData;
import com.oplus.interconnect.share.sdk.data.SharedRecord;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ReceiveShareActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharepage/ReceiveShareActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nReceiveShareActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReceiveShareActivity.kt\ncom/oplus/gallery/sharepage/ReceiveShareActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,112:1\n29#2:113\n29#2:114\n*S KotlinDebug\n*F\n+ 1 ReceiveShareActivity.kt\ncom/oplus/gallery/sharepage/ReceiveShareActivity\n*L\n75#1:113\n84#1:114\n*E\n"})
/* loaded from: classes10.dex */
public final class ReceiveShareActivity extends BaseActivity {
    public Share A;

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SharedData sharedData;
        List<SharedRecord> list;
        boolean z;
        Object obj;
        super.onCreate(bundle);
        setContentView(R$layout.activity_receive_share);
        kg8.b("ReceiveShareActivity", 3, "onCreate");
        Share create = Share.Companion.create(this);
        this.A = create;
        Uri uri = null;
        if (create != null) {
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            sharedData = create.getSharedData(intent);
        } else {
            sharedData = null;
        }
        kg8.b("ReceiveShareActivity", 3, "getShareRecordIntent " + sharedData);
        if (sharedData == null || (list = sharedData.getRecords()) == null) {
            list = new ArrayList<>();
        }
        List<SharedRecord> mutableList = CollectionsKt.toMutableList((Collection) list);
        if (mutableList.isEmpty()) {
            finish();
            return;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        intent2.addFlags(268435456);
        intent2.addFlags(1);
        intent2.addFlags(2);
        if (bq4.d("is_region_cn", false, true) || !y11.i.a()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            intent2.setPackage("com.oneplus.gallery");
        } else {
            intent2.setPackage("com.coloros.gallery3d");
        }
        ArrayList arrayList = new ArrayList();
        for (SharedRecord sharedRecord : mutableList) {
            String uri2 = sharedRecord.getUri();
            if (uri2 != null) {
                long parseId = ContentUris.parseId(Uri.parse(uri2));
                if (parseId != -1) {
                    arrayList.add(String.valueOf(parseId));
                }
            }
        }
        intent2.putStringArrayListExtra("media-id-list", new ArrayList<>(arrayList));
        intent2.putExtra("enable_thumbLine_preview", true);
        String uri3 = ((SharedRecord) mutableList.get(0)).getUri();
        if (uri3 != null) {
            uri = Uri.parse(uri3);
        }
        intent2.setDataAndType(uri, "*/*");
        try {
            Result.Companion companion = Result.Companion;
            kg8.b("ReceiveShareActivity", 3, "openGallery startActivity " + intent2);
            startActivity(intent2);
            finish();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r13 = Result.m102exceptionOrNullimpl(obj);
        if (r13 != null) {
            kg8.l("ReceiveShareActivity", 3, "openGallery startActivity", r13);
            finish();
        }
    }
}
