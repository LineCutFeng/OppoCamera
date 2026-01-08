package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AssetRefresher.kt */
@SourceDebugExtension({"SMAP\nAssetRefresher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetRefresher.kt\ncom/oplus/gallery/cobox/systemdependencies/asset/impl/AssetRefresher$loadAssetFrameProviders$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"})
/* loaded from: classes8.dex */
public final class z71 extends Lambda implements Function3<yhc, Uri, ContentType, Result<? extends xa8>> {
    final /* synthetic */ yhc $asset;
    final /* synthetic */ w71 this$0;

    /* compiled from: AssetRefresher.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ yhc $asset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yhc yhc) {
            super(0);
            this.$asset = yhc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return zxh.a("[loadAssetFrameProviders] Failed to obtain frame provider for ", this.$asset.getContent());
        }
    }

    /* compiled from: AssetRefresher.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ yhc $asset;
        final /* synthetic */ ContentType $contentType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(yhc yhc, ContentType contentType) {
            super(0);
            this.$asset = yhc;
            this.$contentType = contentType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Uri content = this.$asset.getContent();
            ContentType contentType = this.$contentType;
            return "[loadAssetFrameProviders] Failed to build frame provider output spec for " + content + " .content type: " + contentType;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z71(w71 w71, yhc yhc) {
        super(3);
        this.this$0 = w71;
        this.$asset = yhc;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Result<? extends xa8> invoke(yhc yhc, Uri uri, ContentType contentType) {
        return Result.m98boximpl(m58invoke0E7RQCE(yhc, uri, contentType));
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a0  */
    /* renamed from: invoke-0E7RQCE  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m58invoke0E7RQCE(com.oplus.aiunit.vision.yhc r11, android.net.Uri r12, com.oplus.gallery.cobox.codec.frameprovider.ContentType r13) {
        /*
            r10 = this;
            java.lang.String r0 = "$this$assembleFrameProviders"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "contentType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.oplus.aiunit.vision.w71 r0 = r10.this$0
            com.oplus.aiunit.vision.yhc r1 = r10.$asset
            r0.getClass()
            int[] r0 = com.oplus.aiunit.vision.w71.a.f11588a
            int r2 = r13.ordinal()
            r0 = r0[r2]
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L_0x0056
            r1 = 2
            if (r0 == r1) goto L_0x0045
            r1 = 3
            if (r0 == r1) goto L_0x0033
            r1 = 4
            if (r0 != r1) goto L_0x002d
            goto L_0x007f
        L_0x002d:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L_0x0033:
            com.oplus.aiunit.vision.hb8$a r0 = new com.oplus.aiunit.vision.hb8$a
            com.oplus.gallery.cobox.systemdependencies.config.Configs$AudioSampleRate r1 = com.oplus.gallery.cobox.systemdependencies.config.Configs.AudioSampleRate.SAMPLE_RATE_44100
            int r1 = r1.getSampleRage()
            com.oplus.gallery.cobox.systemdependencies.config.Configs$AudioChannelLayout r2 = com.oplus.gallery.cobox.systemdependencies.config.Configs.AudioChannelLayout.CHANNEL_LAYOUT_STEREO
            int r2 = r2.getCount()
            r0.<init>(r1, r2)
            goto L_0x0054
        L_0x0045:
            com.oplus.aiunit.vision.hb8$c r0 = new com.oplus.aiunit.vision.hb8$c
            com.oplus.aiunit.vision.k38 r1 = com.oplus.aiunit.vision.k38.c
            java.util.LinkedList r2 = com.oplus.aiunit.vision.tii.d
            com.oplus.aiunit.vision.tii r2 = com.oplus.aiunit.vision.tii.b.a()
            com.oplus.aiunit.vision.rb8$b r3 = com.oplus.aiunit.vision.rb8.b.f9357a
            r0.<init>(r1, r2, r3)
        L_0x0054:
            r3 = r0
            goto L_0x007f
        L_0x0056:
            com.oplus.aiunit.vision.hb8$b r0 = new com.oplus.aiunit.vision.hb8$b
            com.oplus.gallery.cobox.systemdependencies.asset.a r2 = r1.getOptions()
            boolean r4 = r2 instanceof com.oplus.aiunit.vision.q71
            if (r4 == 0) goto L_0x0063
            r3 = r2
            com.oplus.aiunit.vision.q71 r3 = (com.oplus.aiunit.vision.q71) r3
        L_0x0063:
            if (r3 == 0) goto L_0x006b
            com.oplus.aiunit.vision.tii r2 = r3.c()
            if (r2 != 0) goto L_0x0071
        L_0x006b:
            java.util.LinkedList r2 = com.oplus.aiunit.vision.tii.d
            com.oplus.aiunit.vision.tii r2 = com.oplus.aiunit.vision.tii.b.a()
        L_0x0071:
            com.oplus.gallery.cobox.systemdependencies.asset.a r1 = r1.getOptions()
            com.oplus.aiunit.vision.h3b r1 = r1.a()
            com.oplus.aiunit.vision.rb8$b r3 = com.oplus.aiunit.vision.rb8.b.f9357a
            r0.<init>(r2, r1, r3)
            goto L_0x0054
        L_0x007f:
            r9 = r3
            java.lang.String r0 = "AssetRefresher"
            if (r9 != 0) goto L_0x00a0
            com.oplus.aiunit.vision.yhc r10 = r10.$asset
            com.oplus.aiunit.vision.z71$b r11 = new com.oplus.aiunit.vision.z71$b
            r11.<init>(r10, r13)
            com.oplus.aiunit.vision.cj.a(r0, r11)
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            com.oplus.gallery.cobox.codec.frameprovider.abnormal.IllegalOutputSpecException r10 = new com.oplus.gallery.cobox.codec.frameprovider.abnormal.IllegalOutputSpecException
            java.lang.String r11 = "Failed to build frame provider output spec"
            r10.<init>(r11)
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)
            return r10
        L_0x00a0:
            com.oplus.aiunit.vision.ib8 r1 = new com.oplus.aiunit.vision.ib8
            com.oplus.aiunit.vision.qyc r6 = r11.getMetadata()
            com.oplus.gallery.cobox.codec.metadata.MediaType r7 = r11.a()
            r4 = r1
            r5 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            com.oplus.aiunit.vision.w71 r11 = r10.this$0
            com.oplus.aiunit.vision.bb8 r11 = r11.a()
            java.lang.Object r11 = r11.W4(r1)
            boolean r12 = kotlin.Result.m106isSuccessimpl(r11)
            if (r12 == 0) goto L_0x00c7
            com.oplus.aiunit.vision.xa8 r11 = (com.oplus.aiunit.vision.xa8) r11
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r11)
            return r10
        L_0x00c7:
            com.oplus.aiunit.vision.yhc r10 = r10.$asset
            java.lang.Throwable r12 = kotlin.Result.m102exceptionOrNullimpl(r11)
            if (r12 == 0) goto L_0x00e0
            com.oplus.aiunit.vision.z71$a r11 = new com.oplus.aiunit.vision.z71$a
            r11.<init>(r10)
            com.oplus.aiunit.vision.cj.a(r0, r11)
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)
            return r10
        L_0x00e0:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z71.m58invoke0E7RQCE(com.oplus.aiunit.vision.yhc, android.net.Uri, com.oplus.gallery.cobox.codec.frameprovider.ContentType):java.lang.Object");
    }
}
