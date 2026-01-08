package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.supertext.core.data.LinkType;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: WebUrlLinkFeature.kt */
/* loaded from: classes5.dex */
public final class n1o extends qnb {
    public static final Pattern b = Pattern.compile("((http[s]{0,1}|ftp|rtsp[u]{0,1}|news|file)://[a-zA-Z0-9\\.\\-]+\\.([a-zA-Z]{2,4})(:\\d+)?(/[a-zA-Z0-9\\.\\-~!@#$%^&*+?:_/=<>]*)?)|((www.|wap.|blog.|bbs.|alm.|news.)[a-zA-Z0-9\\.\\-]+\\.([a-zA-Z]{2,4})(:\\d+)?(/[a-zA-Z0-9\\.\\-~!@#$%^&*+?:_/=<>]*)?)|[a-zA-Z0-9-]{1,200}\\.(com|net|cn|me|tw|fr|org|hk|aero|arpa|biz|coop|edu|gov|info|int|jobs|mil|nato|pro)");

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n1o(SuperTextView.b.a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "onDeepLinkItemClickListener");
    }

    public static String f(String str) {
        int i = StringsKt__StringsKt.indexOf$default(str, (char) COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR, 0, false, 6, (Object) null);
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            char charAt = str.charAt(i2);
            if (!Character.isLetter(charAt)) {
                break;
            }
            z &= Character.isLowerCase(charAt);
            if (i2 == i - 1 && !z) {
                StringBuilder sb = new StringBuilder();
                String substring = str.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = substring.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                sb.append(lowerCase);
                String substring2 = str.substring(i);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                sb.append(substring2);
                str = sb.toString();
            }
        }
        if ((StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null))) {
            return str;
        }
        if ((StringsKt__StringsJVMKt.startsWith$default(str, "http:", false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(str, "https:", false, 2, null))) {
            if ((StringsKt__StringsJVMKt.startsWith$default(str, "http:/", false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(str, "https:/", false, 2, null))) {
                return new Regex("/").replaceFirst(str, "//");
            }
            return new Regex(EventType.EventAssociationExtra.JOINT).replaceFirst(str, "://");
        } else if ((StringsKt__StringsJVMKt.startsWith$default(str, "rtsp://", false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(str, "rtspu://", false, 2, null))) {
            return str;
        } else {
            if (!((StringsKt__StringsJVMKt.startsWith$default(str, "rtsp:", false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(str, "rtspu:", false, 2, null)))) {
                return lda.b("http://", str);
            }
            if ((StringsKt__StringsJVMKt.startsWith$default(str, "rtsp:/", false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(str, "rtspu:/", false, 2, null))) {
                return new Regex("/").replaceFirst(str, "//");
            }
            return new Regex(EventType.EventAssociationExtra.JOINT).replaceFirst(str, "://");
        }
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "inputStr");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return b.matcher(lowerCase).matches();
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final LinkType c() {
        return LinkType.Web;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final ArrayList d(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "inputStr");
        Intrinsics.checkNotNullParameter(context, "context");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList();
        Matcher matcher = b.matcher(lowerCase);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        while (matcher.find()) {
            String group = matcher.group();
            Intrinsics.checkNotNull(group);
            int i = StringsKt__StringsKt.indexOf$default((CharSequence) lowerCase, group, 0, false, 6, (Object) null);
            int length = (group.length() + i) - 1;
            vgl vgl = new vgl();
            vgl.b = i;
            vgl.c = length;
            vgl.f11256a = LinkType.Web;
            String substring = str.substring(i, length + 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            vgl.d = substring;
            arrayList.add(vgl);
        }
        return arrayList;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(29:2|(2:49|3)|(26:5|9|51|10|(1:12)(1:13)|14|17|(1:19)|20|47|21|(1:23)(1:24)|25|28|(1:30)|31|(1:33)|(1:35)|36|(1:38)|39|(1:41)|42|(1:44)|45|46)|8|9|51|10|(0)(0)|14|17|(0)|20|47|21|(0)(0)|25|28|(0)|31|(0)|(0)|36|(0)|39|(0)|42|(0)|45|46) */
    /* JADX WARNING: Can't wrap try/catch for region: R(30:2|49|3|(26:5|9|51|10|(1:12)(1:13)|14|17|(1:19)|20|47|21|(1:23)(1:24)|25|28|(1:30)|31|(1:33)|(1:35)|36|(1:38)|39|(1:41)|42|(1:44)|45|46)|8|9|51|10|(0)(0)|14|17|(0)|20|47|21|(0)(0)|25|28|(0)|31|(0)|(0)|36|(0)|39|(0)|42|(0)|45|46) */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00b4, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00b5, code lost:
        r4 = kotlin.Result.Companion;
        r1 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0102, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0103, code lost:
        r4 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x01b9  */
    @Override // com.oplus.aiunit.vision.qnb
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(android.content.Context r11, android.view.View r12, java.lang.String r13, int r14) {
        /*
        // Method dump skipped, instructions count: 448
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n1o.e(android.content.Context, android.view.View, java.lang.String, int):void");
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final void a() {
    }
}
