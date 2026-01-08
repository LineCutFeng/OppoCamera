package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TFIDFData.kt */
/* loaded from: classes7.dex */
public final class upl {
    public static final List<String> c = CollectionsKt.listOf((Object[]) new String[]{"g", "i", "j", "n", com.baidu.mapauto.auth.net.a.b});
    public static final List<String> d = CollectionsKt.listOf((Object[]) new String[]{"vi", "vn", "s", "l", "b", "x"});
    public static final List<String> e = CollectionsKt.listOf((Object[]) new String[]{"美丽", "漂亮", "秀丽", "俊美", "妩媚", "大方", "可爱", "乖巧", "萌", "英俊", "帅", "帅气", "潇洒", "神气", "活泼", "精灵", "机灵", "精致", "俏皮", "伶俐", "高大", "健美", "英勇", "魅力", "风度", "活力", "活跃", "优雅", "迷人", "酷", "温柔", "体贴", "善良", "贴心", "纯真", "天真", "可亲", "亲切", "优秀", "卓越", "出众", "吉庆", "喜庆", "快乐", "幸福", "欢乐", "干净", "清新", "文艺", "有爱", "有趣", "富有生气", "健康的", "强壮", "结实", "温馨", "温暖", "美满", "好看", "美美", "美好", "美观", "精美", "美妙", "美丽的", "美丽壮观", "美如画", "绚丽", "多彩", "斑斓", "明媚", "灿烂", "明亮", "靓丽", "独特", "宁静", "静谧", "幽静", "安静", "安详", "恬静", "安宁", "安逸", "悠然", "华丽", "时尚", "别致", "秀美", "壮观", "壮丽", "雄伟", "巍峨", "气势磅礴", "气派", "宏伟", "鲜亮", "耐看", "高档", "亮丽", "诱人", "时髦", "绝美", "神奇", "迷醉", "迷幻", "梦幻", "瑰丽", "诗意", "精巧", "清幽", "幽美", "雅致", "舒适", "舒心", "舒畅", "清秀"});
    public static final List<String> f = CollectionsKt.listOf(GalleryOpenProvider.COLUMN_TAGS);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f10931a = LazyKt.lazy(b.INSTANCE);
    public final Lazy b = LazyKt.lazy(c.INSTANCE);

    /* compiled from: TFIDFData.kt */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f10932a;
        public String b;
        public final String c;
        public final ArrayList<Integer> d;
        public final ArrayList<String> e;
        public final ArrayList<String> f;

        public a(String str, String str2, String str3, ArrayList<Integer> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3) {
            Intrinsics.checkNotNullParameter(str, "word");
            Intrinsics.checkNotNullParameter(str2, "rawWord");
            Intrinsics.checkNotNullParameter(str3, "wordClass");
            Intrinsics.checkNotNullParameter(arrayList, "termEntityTypes");
            Intrinsics.checkNotNullParameter(arrayList2, "termEntityValues");
            Intrinsics.checkNotNullParameter(arrayList3, "completeWord");
            this.f10932a = str;
            this.b = str2;
            this.c = str3;
            this.d = arrayList;
            this.e = arrayList2;
            this.f = arrayList3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f10932a, aVar.f10932a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int b = nl.b(this.c, nl.b(this.b, this.f10932a.hashCode() * 31, 31), 31);
            int hashCode = this.e.hashCode();
            return this.f.hashCode() + ((hashCode + ((this.d.hashCode() + b) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder a2 = xdo.a("TFIDFTermWord(word=", this.f10932a, ", rawWord=", this.b, ", wordClass=");
            a2.append(this.c);
            a2.append(", termEntityTypes=");
            a2.append(this.d);
            a2.append(", termEntityValues=");
            a2.append(this.e);
            a2.append(", completeWord=");
            a2.append(this.f);
            a2.append(")");
            return a2.toString();
        }
    }

    /* compiled from: TFIDFData.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<ArrayList<a>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<a> invoke() {
            return new ArrayList<>();
        }
    }

    /* compiled from: TFIDFData.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<ArrayList<a>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<a> invoke() {
            return new ArrayList<>();
        }
    }

    /* compiled from: TFIDFData.kt */
    /* loaded from: classes7.dex */
    public static final class d extends Lambda implements Function1<a, Boolean> {
        final /* synthetic */ String $word;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.$word = str;
        }

        public final Boolean invoke(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            return Boolean.valueOf(Intrinsics.areEqual(aVar.f10932a, this.$word));
        }
    }

    public final ArrayList<a> a() {
        return (ArrayList) this.f10931a.getValue();
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "word");
        a().removeIf(new tpl(new d(str), 0));
    }

    public final String toString() {
        ArrayList<a> a2 = a();
        return "TFIDFData(mSegWords=" + a2 + ",mOriginWord=" + ((ArrayList) this.b.getValue()) + ")";
    }
}
