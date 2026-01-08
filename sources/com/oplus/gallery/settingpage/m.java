package com.oplus.gallery.settingpage;

import com.oplus.aiunit.vision.axh;
import com.oplus.gallery.settingpage.PrivacyInfoCollectDetailActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PrivacyInfoCollectDetailActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.PrivacyInfoCollectDetailActivity$CollectPersonInfoDetailFragment$freshPersonalCollectInfoSummary$1", f = "PrivacyInfoCollectDetailActivity.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $keyId;
    final /* synthetic */ int $position;
    Object L$0;
    int label;
    final /* synthetic */ PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment this$0;

    /* compiled from: PrivacyInfoCollectDetailActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.settingpage.PrivacyInfoCollectDetailActivity$CollectPersonInfoDetailFragment$freshPersonalCollectInfoSummary$1$1$1", f = "PrivacyInfoCollectDetailActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $keyId;
        final /* synthetic */ int $sum;
        final /* synthetic */ String $summary;
        final /* synthetic */ axh $this_apply;
        int label;
        final /* synthetic */ PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment collectPersonInfoDetailFragment, axh axh, int i, String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = collectPersonInfoDetailFragment;
            this.$this_apply = axh;
            this.$sum = i;
            this.$summary = str;
            this.$keyId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$this_apply, this.$sum, this.$summary, this.$keyId, continuation);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0072, code lost:
            if (r5.equals("pref_key_udid") == false) goto L_0x00e9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x007c, code lost:
            if (r5.equals("pref_key_oaid") == false) goto L_0x00e9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0086, code lost:
            if (r5.equals("pref_key_name") == false) goto L_0x00e9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0090, code lost:
            if (r5.equals("pref_key_aaid") == false) goto L_0x00e9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0099, code lost:
            if (r5.equals("pref_key_expressage_tel_number") != false) goto L_0x00a5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a2, code lost:
            if (r5.equals("pref_key_token") == false) goto L_0x00e9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a5, code lost:
            r5 = (com.coui.appcompat.preference.COUIPreference) r6.findPreference("pref_key_link_personal_information_content_jump");
            r6 = (com.coui.appcompat.preference.COUIPreference) r6.findPreference("pref_key_link_personal_information_content");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x00bb, code lost:
            if (r0.length() != 0) goto L_0x00bf;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00bd, code lost:
            r1 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x00bf, code lost:
            r1 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c0, code lost:
            if (r1 == false) goto L_0x00d7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00c2, code lost:
            if (r6 != null) goto L_0x00c5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00c5, code lost:
            r6.setSummary("/");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ca, code lost:
            if (r6 != null) goto L_0x00cd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x00cd, code lost:
            r6.setVisible(true);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d0, code lost:
            if (r5 != null) goto L_0x00d3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d3, code lost:
            r5.setVisible(false);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d7, code lost:
            if (r5 != null) goto L_0x00da;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x00da, code lost:
            r5.setSummary(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00dd, code lost:
            if (r5 != null) goto L_0x00e0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e0, code lost:
            r5.setVisible(true);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00e3, code lost:
            if (r6 != null) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x00e6, code lost:
            r6.setVisible(false);
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
            // Method dump skipped, instructions count: 270
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.settingpage.m.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i, String str, PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment collectPersonInfoDetailFragment, Continuation<? super m> continuation) {
        super(2, continuation);
        this.$position = i;
        this.$keyId = str;
        this.this$0 = collectPersonInfoDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m(this.$position, this.$keyId, this.this$0, continuation);
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01a8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
        // Method dump skipped, instructions count: 480
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.settingpage.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
