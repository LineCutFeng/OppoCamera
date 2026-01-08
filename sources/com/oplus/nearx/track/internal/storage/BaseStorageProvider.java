package com.oplus.nearx.track.internal.storage;

import android.content.ContentProvider;
import android.content.Context;
import com.oplus.aiunit.vision.h79;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseStorageProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "Landroid/content/ContentProvider;", "()V", "onCreate", "", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes11.dex */
public abstract class BaseStorageProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return true;
        }
        boolean z = h79.f4943a;
        if (h79.f4943a) {
            return true;
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "it");
        if (context.getApplicationContext() != null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "it.applicationContext");
            Intrinsics.checkParameterIsNotNull(applicationContext, "<set-?>");
            h79.b = applicationContext;
            return true;
        }
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        h79.b = context;
        return true;
    }
}
