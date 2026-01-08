package junit.framework;

import com.oplus.aiunit.vision.bcb;
import com.oplus.aiunit.vision.ccb;
import com.oplus.aiunit.vision.ivl;
import com.oplus.aiunit.vision.kvl;
import com.oplus.aiunit.vision.lvl;
import com.oplus.aiunit.vision.q7j;
import com.oplus.aiunit.vision.r7j;
import com.oplus.aiunit.vision.wnl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.junit.runner.Description;

/* loaded from: classes4.dex */
public class JUnit4TestAdapterCache extends HashMap<Description, ivl> {
    private static final JUnit4TestAdapterCache fInstance = new JUnit4TestAdapterCache();
    private static final long serialVersionUID = 1;

    /* loaded from: classes4.dex */
    public class a extends q7j {
    }

    public static JUnit4TestAdapterCache getDefault() {
        return fInstance;
    }

    public ivl asTest(Description description) {
        if (description.isSuite()) {
            return createTest(description);
        }
        if (!containsKey(description)) {
            put(description, createTest(description));
        }
        return get(description);
    }

    public List<ivl> asTestList(Description description) {
        if (description.isTest()) {
            return Arrays.asList(asTest(description));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Description> it = description.getChildren().iterator();
        while (it.hasNext()) {
            arrayList.add(asTest(it.next()));
        }
        return arrayList;
    }

    public ivl createTest(Description description) {
        if (description.isTest()) {
            return new ccb(description);
        }
        lvl lvl = new lvl(description.getDisplayName());
        Iterator<Description> it = description.getChildren().iterator();
        while (it.hasNext()) {
            lvl.b.add(asTest(it.next()));
        }
        return lvl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.aiunit.vision.wnl] */
    public r7j getNotifier(kvl kvl, bcb bcb) {
        r7j r7j = new r7j();
        a aVar = new a();
        CopyOnWriteArrayList copyOnWriteArrayList = r7j.f9314a;
        if (!a.class.isAnnotationPresent(q7j.a.class)) {
            aVar = new wnl(aVar, r7j);
        }
        copyOnWriteArrayList.add(aVar);
        return r7j;
    }
}
