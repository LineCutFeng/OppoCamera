package com.oplus.tbluniformeditor.plugins.aihd.engine;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.channel.client.utils.Constants;
import com.oplus.tbluniformeditor.plugins.aihd.function.AihdResultCallback;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFaceHdV1Engine.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ*\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0014H\u0016R\u0014\u0010\t\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/AiFaceHdV1Engine;", "Lcom/oplus/tbluniformeditor/plugins/aihd/engine/AiFaceHdEngine;", "context", "Landroid/content/Context;", "host", "", Constants.METHOD_CALLBACK, "Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdResultCallback;", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdResultCallback;)V", "cancelUrl", "getCancelUrl", "()Ljava/lang/String;", "queryUrl", "getQueryUrl", "uploadUrl", "getUploadUrl", "getUpSampledBitmap", "Landroid/graphics/Bitmap;", "originBitmap", "upParams", "Lkotlin/Triple;", "", "", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AiFaceHdV1Engine extends AiFaceHdEngine {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiFaceHdV1Engine(Context context, String str, AihdResultCallback aihdResultCallback) {
        super(context, str, aihdResultCallback);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "host");
    }

    @Override // com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine
    public String getCancelUrl() {
        return "faceHd/v1/cancel?requestId=";
    }

    @Override // com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine
    public String getQueryUrl() {
        return "faceHd/v1/infer";
    }

    @Override // com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine
    public Bitmap getUpSampledBitmap(Bitmap bitmap, Triple<Float, Integer, Integer> triple) {
        Intrinsics.checkNotNullParameter(bitmap, "originBitmap");
        Intrinsics.checkNotNullParameter(triple, "upParams");
        return bitmap;
    }

    @Override // com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine
    public String getUploadUrl() {
        return "faceHd/v1/upload";
    }
}
