package com.oplus.tbluniformeditor.plugins.aihd.function;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.oplus.aiunit.vision.cj0;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.tbluniformeditor.plugins.aihd.engine.UploadParams;
import com.oplus.tbluniformeditor.plugins.aihd.utils.AIhdUtils;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: AihdAlgoImpl.kt */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0016¨\u0006\u000e"}, d2 = {"com/oplus/tbluniformeditor/plugins/aihd/function/AihdAlgoImpl$aihdResultCallback$1", "Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdResultCallback;", "onCompleted", "", "optimizedBitmap", "Landroid/graphics/Bitmap;", "onLoadFailed", "errorCode", "", UploadParams.Response.REFUSED_TYPE, "message", "", "onProgressUpdate", "progress", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AihdAlgoImpl$aihdResultCallback$1 implements AihdResultCallback {
    final /* synthetic */ IPluginArgumentsAccessor $accessor;
    final /* synthetic */ AihdAlgoImpl this$0;

    public AihdAlgoImpl$aihdResultCallback$1(IPluginArgumentsAccessor iPluginArgumentsAccessor, AihdAlgoImpl aihdAlgoImpl) {
        this.$accessor = iPluginArgumentsAccessor;
        this.this$0 = aihdAlgoImpl;
    }

    @Override // com.oplus.tbluniformeditor.plugins.aihd.function.AihdResultCallback
    public void onCompleted(Bitmap bitmap) {
        Bitmap bitmap2;
        boolean z;
        cj0.c("AihdAlgoImpl", "[aihdResultCallback] onCompleted");
        AihdSourceInfo checkAndGetSourceFromPipeline = AIhdUtils.checkAndGetSourceFromPipeline(this.$accessor);
        if (checkAndGetSourceFromPipeline != null) {
            bitmap2 = checkAndGetSourceFromPipeline.getDstBitmap();
        } else {
            bitmap2 = null;
        }
        boolean z2 = true;
        if (bitmap == null || bitmap2 == null) {
            StringBuilder sb = new StringBuilder("[aihdResultCallback] onCompleted failure, optimizedBitmap:");
            if (bitmap == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", dstBitmap:");
            if (bitmap2 != null) {
                z2 = false;
            }
            sb.append(z2);
            cj0.c("AihdAlgoImpl", sb.toString());
            AihdAlgoImpl.access$setErrorResult(this.this$0, 4, 0, "bitmap is null", this.$accessor);
            AihdAlgoImpl.access$notifyEnd(this.this$0);
            return;
        }
        Canvas canvas = new Canvas(bitmap2);
        if (bitmap.getWidth() == bitmap2.getWidth() && bitmap.getHeight() == bitmap2.getHeight()) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        } else {
            cj0.c("AihdAlgoImpl", "[aihdResultCallback] dstBitmap:[" + bitmap2.getWidth() + FileHighlighter.PARAMS_DIVIDER + bitmap2.getHeight() + "], optimizedBitmap:[" + bitmap.getWidth() + FileHighlighter.PARAMS_DIVIDER + bitmap.getHeight() + ']');
            canvas.drawBitmap(Bitmap.createScaledBitmap(bitmap, bitmap2.getWidth(), bitmap2.getHeight(), true), 0.0f, 0.0f, (Paint) null);
        }
        HashMap hashMap = new HashMap();
        hashMap.put(Constant.AIHD_RESULT_CODE, 0);
        this.$accessor.setImmediateArg(Constant.AIHD_RESPONSE_RESULT, hashMap);
        this.$accessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 0);
        AihdAlgoImpl.access$setSuccess$p(this.this$0, true);
        AihdAlgoImpl.access$notifyEnd(this.this$0);
    }

    @Override // com.oplus.tbluniformeditor.plugins.aihd.function.AihdResultCallback
    public void onLoadFailed(int i, int i2, String str) {
        cj0.c("AihdAlgoImpl", "[aihdResultCallback] onLoadFailed，errorCode:" + i + " message:" + str);
        AihdAlgoImpl.access$setErrorResult(this.this$0, i, i2, str, this.$accessor);
        AihdAlgoImpl.access$notifyEnd(this.this$0);
    }

    @Override // com.oplus.tbluniformeditor.plugins.aihd.function.AihdResultCallback
    public void onProgressUpdate(int i) {
        cj0.c("AihdAlgoImpl", "[aihdResultCallback] onProgressUpdate:" + i);
        if (AihdAlgoImpl.access$getAihdEngine$p(this.this$0) == null) {
            cj0.c("AihdAlgoImpl", "[aihdResultCallback] engine is destroy, return");
        } else {
            this.$accessor.setImmediateArg(Constant.AIHD_PROGRESS, Integer.valueOf(i));
        }
    }
}
