package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.SourceDebugExtension;

/* loaded from: classes6.dex */
public interface Task {

    @SourceDebugExtension({"SMAP\nTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Task.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/Task$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n1#2:27\n1620#3,3:28\n*S KotlinDebug\n*F\n+ 1 Task.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/Task$DefaultImpls\n*L\n24#1:28,3\n*E\n"})
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static Set<String> getRequiredPoolIds(Task task) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Node node : task.getNodes()) {
                linkedHashSet.add(node.getTargetPoolId());
            }
            return linkedHashSet;
        }

        public static int getSequenceId(Task task) {
            return 0;
        }
    }

    String getNameId();

    List<Node> getNodes();

    Set<String> getRequiredPoolIds();

    int getSequenceId();
}
