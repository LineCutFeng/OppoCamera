package org.apache.commons.io.comparator;

import com.oplus.aiunit.vision.aw6;
import com.oplus.aiunit.vision.io4;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.io.File;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.apache.commons.io.comparator.CompositeFileComparator;

/* loaded from: classes3.dex */
public class CompositeFileComparator extends AbstractFileComparator implements Serializable {
    private static final Comparator<?>[] EMPTY_COMPARATOR_ARRAY = new Comparator[0];
    private static final long serialVersionUID;
    private final Comparator<File>[] delegates;

    public CompositeFileComparator(Comparator<File>... comparatorArr) {
        this.delegates = comparatorArr == null ? emptyArray() : (Comparator[]) comparatorArr.clone();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Comparator<java.io.File>[], java.util.Comparator<?>[]] */
    private Comparator<File>[] emptyArray() {
        return EMPTY_COMPARATOR_ARRAY;
    }

    public static /* synthetic */ Integer lambda$compare$1(File file, File file2, Comparator comparator) {
        return Integer.valueOf(comparator.compare(file, file2));
    }

    public static /* synthetic */ boolean lambda$compare$2(Integer num) {
        if (num.intValue() != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ Comparator[] lambda$new$0(int i) {
        return new Comparator[i];
    }

    @Override // org.apache.commons.io.comparator.AbstractFileComparator
    public /* bridge */ /* synthetic */ List sort(List list) {
        return super.sort(list);
    }

    @Override // org.apache.commons.io.comparator.AbstractFileComparator, java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append('{');
        for (int i = 0; i < this.delegates.length; i++) {
            if (i > 0) {
                sb.append(FileHighlighter.PARAMS_DIVIDER);
            }
            sb.append(this.delegates[i]);
        }
        sb.append('}');
        return sb.toString();
    }

    public int compare(File file, File file2) {
        return ((Integer) Stream.of((Object[]) this.delegates).map(new Function(file, file2) { // from class: com.oplus.aiunit.vision.jo4

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ File f5972a;
            public final /* synthetic */ File b;

            {
                this.f5972a = r1;
                this.b = r2;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CompositeFileComparator.lambda$compare$1(this.f5972a, this.b, (Comparator) obj);
            }
        }).filter(new aw6(1)).findFirst().orElse(0)).intValue();
    }

    @Override // org.apache.commons.io.comparator.AbstractFileComparator
    public /* bridge */ /* synthetic */ File[] sort(File[] fileArr) {
        return super.sort(fileArr);
    }

    public CompositeFileComparator(Iterable<Comparator<File>> iterable) {
        Comparator<File>[] comparatorArr;
        if (iterable == null) {
            comparatorArr = emptyArray();
        } else {
            comparatorArr = (Comparator[]) StreamSupport.stream(iterable.spliterator(), false).toArray(new io4());
        }
        this.delegates = comparatorArr;
    }
}
