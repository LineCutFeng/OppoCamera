package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.View;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.dmp.sdk.aiask.data.FileReference;
import com.oplus.dmp.sdk.aiask.data.NoteReference;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.dmp.sdk.aiask.data.ThirdFileReference;
import com.oplus.dmp.sdk.aiask.data.TodoReference;
import com.oplus.support.dmp.aiask.R$id;
import com.oplus.support.dmp.aiask.R$string;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: Constants.kt */
@SourceDebugExtension({"SMAP\nConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Constants.kt\ncom/oplus/support/dmp/aiask/utils/ConstantsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,429:1\n1#2:430\n453#3:431\n403#3:432\n1238#4,4:433\n766#4:437\n857#4,2:438\n766#4:440\n857#4,2:441\n766#4:443\n857#4,2:444\n766#4:446\n857#4,2:447\n*S KotlinDebug\n*F\n+ 1 Constants.kt\ncom/oplus/support/dmp/aiask/utils/ConstantsKt\n*L\n317#1:431\n317#1:432\n317#1:433,4\n324#1:437\n324#1:438,2\n326#1:440\n326#1:441,2\n335#1:443\n335#1:444,2\n338#1:446\n338#1:447,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wr4 {

    /* renamed from: a  reason: collision with root package name */
    public static LinkedHashMap f11820a = new LinkedHashMap();
    public static int b;

    public static final String a(long j) {
        if (j == 0) {
            return "";
        }
        try {
            String format = DateFormat.getDateInstance(3).format(Long.valueOf(j));
            String format2 = DateFormat.getTimeInstance(3).format(Long.valueOf(j));
            return format + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + format2;
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    public static final float b(float f) {
        return (f * Resources.getSystem().getDisplayMetrics().density) + 0.5f;
    }

    public static final int c(int i) {
        return (int) ((((float) i) * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final String d(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("com.oplus.aimemory", "packageName");
        try {
            Result.Companion companion = Result.Companion;
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo("com.oplus.aimemory", 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            obj = Result.m99constructorimpl(packageManager.getApplicationLabel(applicationInfo).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    public static final Map<String, List<Reference>> e(List<? extends Reference> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "<this>");
        int hashCode = list.hashCode();
        if (hashCode == b) {
            return MapsKt.toMap(f11820a);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Reference reference : list) {
            String typeName = reference.getClass().getTypeName();
            boolean z2 = true;
            if (reference instanceof NoteReference) {
                z = true;
            } else {
                z = reference instanceof TodoReference;
            }
            if (z) {
                if (!linkedHashMap.containsKey(NoteReference.class.getName())) {
                    String name = NoteReference.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    linkedHashMap.put(name, new ArrayList());
                }
                List list2 = (List) linkedHashMap.get(NoteReference.class.getName());
                if (list2 != null) {
                    list2.add(reference);
                }
            } else {
                if (!(reference instanceof FileReference)) {
                    z2 = reference instanceof ThirdFileReference;
                }
                if (z2) {
                    if (!linkedHashMap.containsKey(FileReference.class.getName())) {
                        String name2 = FileReference.class.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        linkedHashMap.put(name2, new ArrayList());
                    }
                    List list3 = (List) linkedHashMap.get(FileReference.class.getName());
                    if (list3 != null) {
                        list3.add(reference);
                    }
                } else {
                    if (!linkedHashMap.containsKey(typeName)) {
                        Intrinsics.checkNotNull(typeName);
                        linkedHashMap.put(typeName, new ArrayList());
                    }
                    List list4 = (List) linkedHashMap.get(typeName);
                    if (list4 != null) {
                        list4.add(reference);
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), CollectionsKt.toList((Iterable) entry.getValue()));
        }
        f11820a = linkedHashMap2;
        b = hashCode;
        return MapsKt.toMap(linkedHashMap2);
    }

    public static final String f(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (j == 0) {
            return "";
        }
        try {
            Date date = new Date(j);
            Date date2 = new Date();
            Calendar instance = Calendar.getInstance();
            instance.setTime(date);
            Calendar instance2 = Calendar.getInstance();
            instance2.setTime(date2);
            if (instance.get(1) == instance2.get(1) && instance.get(6) == instance2.get(6)) {
                String string = context.getResources().getString(R$string.ai_ask_today);
                String format = DateFormat.getTimeInstance(3).format(Long.valueOf(j));
                return string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + format;
            } else if (instance.get(1) == instance2.get(1) && instance.get(6) == instance2.get(6) - 1) {
                String string2 = context.getResources().getString(R$string.ai_ask_yesterday);
                String format2 = DateFormat.getTimeInstance(3).format(Long.valueOf(j));
                return string2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + format2;
            } else if (instance.get(1) == instance2.get(1) && instance.get(6) == instance2.get(6) - 2) {
                String string3 = context.getResources().getString(R$string.ai_ask_before_yesterday);
                String format3 = DateFormat.getTimeInstance(3).format(Long.valueOf(j));
                return string3 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + format3;
            } else if (instance.get(1) == instance2.get(1)) {
                String format4 = DateFormat.getDateInstance(3).format(Long.valueOf(j));
                String format5 = DateFormat.getTimeInstance(3).format(Long.valueOf(j));
                return format4 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + format5;
            } else {
                String format6 = DateFormat.getDateInstance(3).format(Long.valueOf(j));
                String format7 = DateFormat.getTimeInstance(3).format(Long.valueOf(j));
                return format6 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + format7;
            }
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    public static final String g(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str.toString(), "\n", SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, false, 4, (Object) null), "\r", SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, false, 4, (Object) null);
    }

    public static final void h(EffectiveAnimationView effectiveAnimationView) {
        boolean z;
        Intrinsics.checkNotNullParameter(effectiveAnimationView, "<this>");
        if (effectiveAnimationView.getMaxFrame() == ((float) 159) + 0.99f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            effectiveAnimationView.addAnimatorListener(new vr4(effectiveAnimationView));
        } else if (effectiveAnimationView.isAnimating()) {
            effectiveAnimationView.cancelAnimation();
        }
    }

    public static final void i(View view, Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        view.setTag(R$id.ai_ask_click_time, Long.valueOf(System.currentTimeMillis()));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ur4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Long l;
                Function1 function12 = Function1.this;
                Intrinsics.checkNotNullParameter(function12, "$onClick");
                long currentTimeMillis = System.currentTimeMillis();
                int i = R$id.ai_ask_click_time;
                Object tag = view2.getTag(i);
                if (tag instanceof Long) {
                    l = (Long) tag;
                } else {
                    l = null;
                }
                if (l == null || currentTimeMillis - l.longValue() > 500) {
                    view2.setTag(i, Long.valueOf(currentTimeMillis));
                    Intrinsics.checkNotNull(view2);
                    function12.invoke(view2);
                }
            }
        });
    }

    public static final void j(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public static final SpannableStringBuilder k(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        String obj = charSequence.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(obj);
        List<MatchResult> list = SequencesKt.toList(Regex.findAll$default(new Regex("\\*\\*"), obj, 0, 2, null));
        ArrayList<Pair> arrayList = new ArrayList();
        boolean z = false;
        int i = -1;
        for (MatchResult matchResult : list) {
            int first = matchResult.getRange().getFirst();
            if (!z) {
                i = first + 2;
                z = true;
            } else {
                arrayList.add(new Pair(Integer.valueOf(i), Integer.valueOf(first)));
                z = false;
            }
        }
        if (z && i != -1) {
            arrayList.add(new Pair(Integer.valueOf(i), Integer.valueOf(obj.length())));
        }
        for (Pair pair : arrayList) {
            spannableStringBuilder.setSpan(new StyleSpan(1), ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), 33);
        }
        for (MatchResult matchResult2 : CollectionsKt.reversed(list)) {
            spannableStringBuilder.delete(matchResult2.getRange().getFirst(), matchResult2.getRange().getLast() + 1);
        }
        return spannableStringBuilder;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0021 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:3:0x000c, B:5:0x0015, B:11:0x0021, B:13:0x0027, B:20:0x0035, B:22:0x003b, B:24:0x0042, B:25:0x0046, B:27:0x0051, B:30:0x005f, B:32:0x0087, B:34:0x008b), top: B:45:0x000c }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ba  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.text.Spannable l(com.oplus.dmp.sdk.aiask.data.StringHighlight r8, android.content.Context r9, boolean r10) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0090
            java.lang.String r2 = r8.getContent()     // Catch: all -> 0x0090
            r3 = 1
            if (r2 == 0) goto L_0x001e
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)     // Catch: all -> 0x0090
            if (r2 == 0) goto L_0x001c
            goto L_0x001e
        L_0x001c:
            r2 = r1
            goto L_0x001f
        L_0x001e:
            r2 = r3
        L_0x001f:
            if (r2 != 0) goto L_0x008a
            java.util.List r2 = r8.getPosition()     // Catch: all -> 0x0090
            if (r2 == 0) goto L_0x002f
            int r2 = r2.size()     // Catch: all -> 0x0090
            r2 = r2 & r3
            if (r2 != 0) goto L_0x002f
            goto L_0x0030
        L_0x002f:
            r3 = r1
        L_0x0030:
            if (r3 != 0) goto L_0x0033
            goto L_0x008a
        L_0x0033:
            if (r10 == 0) goto L_0x0042
            java.lang.String r10 = r8.getContent()     // Catch: all -> 0x0090
            if (r10 == 0) goto L_0x0040
            java.lang.String r10 = g(r10)     // Catch: all -> 0x0090
            goto L_0x0046
        L_0x0040:
            r10 = r0
            goto L_0x0046
        L_0x0042:
            java.lang.String r10 = r8.getContent()     // Catch: all -> 0x0090
        L_0x0046:
            android.text.SpannableStringBuilder r2 = new android.text.SpannableStringBuilder     // Catch: all -> 0x0090
            r2.<init>(r10)     // Catch: all -> 0x0090
            java.util.List r8 = r8.getPosition()     // Catch: all -> 0x0090
            if (r8 == 0) goto L_0x008b
            int r10 = r8.size()     // Catch: all -> 0x0090
            int r10 = r10 + -1
            r3 = 2
            int r10 = kotlin.internal.ProgressionUtilKt.getProgressionLastElement(r1, r10, r3)     // Catch: all -> 0x0090
            if (r10 < 0) goto L_0x008b
            r3 = r1
        L_0x005f:
            android.text.style.ForegroundColorSpan r4 = new android.text.style.ForegroundColorSpan     // Catch: all -> 0x0090
            int r5 = com.support.appcompat.R$attr.couiColorLabelTheme     // Catch: all -> 0x0090
            int r5 = com.coui.appcompat.contextutil.COUIContextUtil.getAttrColor(r9, r5)     // Catch: all -> 0x0090
            r4.<init>(r5)     // Catch: all -> 0x0090
            java.lang.Object r5 = r8.get(r3)     // Catch: all -> 0x0090
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: all -> 0x0090
            int r5 = r5.intValue()     // Catch: all -> 0x0090
            int r6 = r3 + 1
            java.lang.Object r6 = r8.get(r6)     // Catch: all -> 0x0090
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: all -> 0x0090
            int r6 = r6.intValue()     // Catch: all -> 0x0090
            r7 = 17
            r2.setSpan(r4, r5, r6, r7)     // Catch: all -> 0x0090
            if (r3 == r10) goto L_0x008b
            int r3 = r3 + 2
            goto L_0x005f
        L_0x008a:
            r2 = r0
        L_0x008b:
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x0090
            goto L_0x009b
        L_0x0090:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
        L_0x009b:
            java.lang.Throwable r9 = kotlin.Result.m102exceptionOrNullimpl(r8)
            if (r9 == 0) goto L_0x00b3
            java.lang.String r9 = r9.getMessage()
            java.lang.String r10 = "toSpannableBold StringHighlight error: "
            java.lang.String r9 = com.oplus.aiunit.vision.lda.b(r10, r9)
            java.lang.Object[] r10 = new java.lang.Object[r1]
            java.lang.String r1 = "Constants"
            com.oplus.dmp.sdk.common.log.Logger.e(r1, r9, r10)
        L_0x00b3:
            boolean r9 = kotlin.Result.m105isFailureimpl(r8)
            if (r9 == 0) goto L_0x00ba
            goto L_0x00bb
        L_0x00ba:
            r0 = r8
        L_0x00bb:
            android.text.Spannable r0 = (android.text.Spannable) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wr4.l(com.oplus.dmp.sdk.aiask.data.StringHighlight, android.content.Context, boolean):android.text.Spannable");
    }
}
