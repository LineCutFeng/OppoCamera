package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: MergePathsContent.java */
@TargetApi(19)
/* loaded from: classes.dex */
public final class gyc implements jue, j99 {

    /* renamed from: a  reason: collision with root package name */
    public final Path f4846a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();
    public final MergePaths e;

    /* compiled from: MergePathsContent.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4847a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f4847a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4847a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4847a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4847a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4847a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public gyc(MergePaths mergePaths) {
        mergePaths.getClass();
        this.e = mergePaths;
    }

    @Override // com.oplus.aiunit.vision.j99
    public final void b(ListIterator<es4> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            es4 previous = listIterator.previous();
            if (previous instanceof jue) {
                this.d.add((jue) previous);
                listIterator.remove();
            }
        }
    }

    @TargetApi(19)
    public final void d(Path.Op op) {
        Matrix matrix;
        Matrix matrix2;
        Path path = this.b;
        path.reset();
        Path path2 = this.f4846a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            jue jue = (jue) arrayList.get(size);
            if (jue instanceof ns4) {
                ns4 ns4 = (ns4) jue;
                ArrayList arrayList2 = (ArrayList) ns4.b();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path path3 = ((jue) arrayList2.get(size2)).getPath();
                    jqm jqm = ns4.k;
                    if (jqm != null) {
                        matrix2 = jqm.d();
                    } else {
                        matrix2 = ns4.c;
                        matrix2.reset();
                    }
                    path3.transform(matrix2);
                    path.addPath(path3);
                }
            } else {
                path.addPath(jue.getPath());
            }
        }
        int i = 0;
        jue jue2 = (jue) arrayList.get(0);
        if (jue2 instanceof ns4) {
            ns4 ns42 = (ns4) jue2;
            List<jue> b = ns42.b();
            while (true) {
                ArrayList arrayList3 = (ArrayList) b;
                if (i >= arrayList3.size()) {
                    break;
                }
                Path path4 = ((jue) arrayList3.get(i)).getPath();
                jqm jqm2 = ns42.k;
                if (jqm2 != null) {
                    matrix = jqm2.d();
                } else {
                    matrix = ns42.c;
                    matrix.reset();
                }
                path4.transform(matrix);
                path2.addPath(path4);
                i++;
            }
        } else {
            path2.set(jue2.getPath());
        }
        this.c.op(path2, path, op);
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((jue) arrayList.get(i)).e(list, list2);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jue
    public final Path getPath() {
        Path path = this.c;
        path.reset();
        MergePaths mergePaths = this.e;
        if (mergePaths.b) {
            return path;
        }
        int i = a.f4847a[mergePaths.f461a.ordinal()];
        if (i == 1) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i2 >= arrayList.size()) {
                    break;
                }
                path.addPath(((jue) arrayList.get(i2)).getPath());
                i2++;
            }
        } else if (i == 2) {
            d(Path.Op.UNION);
        } else if (i == 3) {
            d(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            d(Path.Op.INTERSECT);
        } else if (i == 5) {
            d(Path.Op.XOR);
        }
        return path;
    }
}
