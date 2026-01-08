package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIGraffitiReadUtil.kt */
@SourceDebugExtension({"SMAP\nAIGraffitiReadUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGraffitiReadUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiReadUtil$host$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,189:1\n81#2:190\n*S KotlinDebug\n*F\n+ 1 AIGraffitiReadUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiReadUtil$host$2\n*L\n50#1:190\n*E\n"})
/* loaded from: classes10.dex */
public final class nc extends Lambda implements Function0<String> {
    final /* synthetic */ Context $context;

    /* compiled from: AIGraffitiReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "host is empty, please check!!!";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nc(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Context context = this.$context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        h7a h7a = (h7a) ((GalleryApplication) context).a(h7a.class);
        th = null;
        String str = "";
        if (h7a != null) {
            try {
                String R6 = h7a.R6("feature_aihd_url", str);
                if (R6 != null) {
                    str = R6;
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        if (str.length() == 0) {
            kg8.s("AihdReadUtil", 3, th, a.INSTANCE, 4);
        }
        return str;
    }
}
