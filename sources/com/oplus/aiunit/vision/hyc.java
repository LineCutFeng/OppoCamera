package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Path;
import com.oplus.anim.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: MergePathsContent.java */
@TargetApi(19)
/* loaded from: classes7.dex */
public final class hyc implements iue, i99 {

    /* renamed from: a  reason: collision with root package name */
    public final Path f5275a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();
    public final MergePaths e;

    /* compiled from: MergePathsContent.java */
    /* loaded from: classes7.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5276a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f5276a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5276a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5276a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5276a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5276a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public hyc(MergePaths mergePaths) {
        mergePaths.getClass();
        this.e = mergePaths;
    }

    @Override // com.oplus.aiunit.vision.i99
    public final void b(ListIterator<ds4> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            ds4 previous = listIterator.previous();
            if (previous instanceof iue) {
                this.d.add((iue) previous);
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
        Path path2 = this.f5275a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            iue iue = (iue) arrayList.get(size);
            if (iue instanceof ms4) {
                ms4 ms4 = (ms4) iue;
                ArrayList arrayList2 = (ArrayList) ms4.b();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path path3 = ((iue) arrayList2.get(size2)).getPath();
                    iqm iqm = ms4.k;
                    if (iqm != null) {
                        matrix2 = iqm.d();
                    } else {
                        matrix2 = ms4.c;
                        matrix2.reset();
                    }
                    path3.transform(matrix2);
                    path.addPath(path3);
                }
            } else {
                path.addPath(iue.getPath());
            }
        }
        int i = 0;
        iue iue2 = (iue) arrayList.get(0);
        if (iue2 instanceof ms4) {
            ms4 ms42 = (ms4) iue2;
            List<iue> b = ms42.b();
            while (true) {
                ArrayList arrayList3 = (ArrayList) b;
                if (i >= arrayList3.size()) {
                    break;
                }
                Path path4 = ((iue) arrayList3.get(i)).getPath();
                iqm iqm2 = ms42.k;
                if (iqm2 != null) {
                    matrix = iqm2.d();
                } else {
                    matrix = ms42.c;
                    matrix.reset();
                }
                path4.transform(matrix);
                path2.addPath(path4);
                i++;
            }
        } else {
            path2.set(iue2.getPath());
        }
        this.c.op(path2, path, op);
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((iue) arrayList.get(i)).e(list, list2);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iue
    public final Path getPath() {
        Path path = this.c;
        path.reset();
        MergePaths mergePaths = this.e;
        if (mergePaths.b) {
            return path;
        }
        int i = a.f5276a[mergePaths.f13215a.ordinal()];
        if (i == 1) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i2 >= arrayList.size()) {
                    break;
                }
                path.addPath(((iue) arrayList.get(i2)).getPath());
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
