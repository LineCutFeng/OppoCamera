package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.TextView;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class nyh extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
    final /* synthetic */ Context $context;

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            int i;
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.$context.getString(R$string.settings_privacy_statement_title_gallery13);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[2];
            Context context = this.$context;
            if (byh.e) {
                i = R$string.settings_privacy_statement_013_002_gallery_realme;
            } else {
                i = R$string.settings_privacy_statement_013_002_gallery;
            }
            objArr[0] = context.getString(i);
            objArr[1] = this.$context.getString(R$string.settings_privacy_statement_title_gallery14);
            return gg8.b(objArr, 2, string, "format(...)");
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            if (byh.e) {
                String string = this.$context.getString(R$string.settings_privacy_statement_title_gallery15_realme);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = this.$context.getString(R$string.settings_privacy_statement_title_gallery15);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            if (byh.e) {
                return new StringBuilder(this.$context.getString(R$string.settings_privacy_statement_title_gallery16_realme));
            }
            return new StringBuilder(this.$context.getString(R$string.settings_privacy_statement_title_gallery16));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nyh(Context context) {
        super(1);
        this.$context = context;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(COUIPrivacyPolicyView.Section section) {
        invoke(section);
        return Unit.INSTANCE;
    }

    public final void invoke(COUIPrivacyPolicyView.Section section) {
        Intrinsics.checkNotNullParameter(section, "$this$section");
        zk2.a(section, new a(this.$context));
        zk2.a(section, new b(this.$context));
        zk2.a(section, new c(this.$context));
    }
}
