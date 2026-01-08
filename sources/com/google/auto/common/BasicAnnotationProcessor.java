package com.google.auto.common;

import com.google.auto.common.BasicAnnotationProcessor;
import com.google.common.base.Ascii;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.Iterables;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.google.common.collect.SetMultimap;
import com.google.common.collect.UnmodifiableIterator;
import com.oplus.aiunit.vision.dgc;
import com.oplus.aiunit.vision.fgc;
import com.oplus.aiunit.vision.ty1;
import com.oplus.aiunit.vision.vy1;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.Messager;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Name;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.util.Elements;
import javax.lang.model.util.SimpleElementVisitor8;
import javax.tools.Diagnostic;

/* loaded from: classes5.dex */
public abstract class BasicAnnotationProcessor extends AbstractProcessor {
    private Elements elements;
    private Messager messager;
    private ImmutableList<? extends Step> steps;
    private final Set<ElementName> deferredElementNames = new LinkedHashSet();
    private final SetMultimap<Step, ElementName> elementsDeferredBySteps = LinkedHashMultimap.create();

    /* loaded from: classes5.dex */
    public static final class ElementName {
        private final Kind kind;
        private final String name;

        /* loaded from: classes5.dex */
        public enum Kind {
            PACKAGE_NAME,
            TYPE_NAME
        }

        private ElementName(Kind kind, Name name) {
            this.kind = (Kind) Preconditions.checkNotNull(kind);
            this.name = name.toString();
        }

        public static ElementName forAnnotatedElement(Element element) {
            if (element.getKind() == ElementKind.PACKAGE) {
                return new ElementName(Kind.PACKAGE_NAME, MoreElements.asPackage(element).getQualifiedName());
            }
            return new ElementName(Kind.TYPE_NAME, BasicAnnotationProcessor.getEnclosingType(element).getQualifiedName());
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ElementName)) {
                return false;
            }
            ElementName elementName = (ElementName) obj;
            if (this.kind != elementName.kind || !this.name.equals(elementName.name)) {
                return false;
            }
            return true;
        }

        public Optional<? extends Element> getElement(Elements elements) {
            PackageElement packageElement;
            if (this.kind == Kind.PACKAGE_NAME) {
                packageElement = elements.getPackageElement(this.name);
            } else {
                packageElement = elements.getTypeElement(this.name);
            }
            return Optional.fromNullable(packageElement);
        }

        public int hashCode() {
            return Objects.hash(this.kind, this.name);
        }

        public String name() {
            return this.name;
        }
    }

    @Deprecated
    /* loaded from: classes5.dex */
    public interface ProcessingStep {
        Set<? extends Class<? extends Annotation>> annotations();

        Set<? extends Element> process(SetMultimap<Class<? extends Annotation>, Element> setMultimap);
    }

    /* loaded from: classes5.dex */
    public interface Step {
        Set<String> annotations();

        Set<? extends Element> process(ImmutableSetMultimap<String, Element> immutableSetMultimap);
    }

    public static Step asStep(ProcessingStep processingStep) {
        return new ProcessingStepAsStep(processingStep);
    }

    private static void findAnnotatedElements(Element element, ImmutableSet<TypeElement> immutableSet, ImmutableSetMultimap.Builder<TypeElement, Element> builder) {
        for (Element element2 : element.getEnclosedElements()) {
            if (!element2.getKind().isClass() && !element2.getKind().isInterface()) {
                findAnnotatedElements(element2, immutableSet, builder);
            }
        }
        if (element instanceof ExecutableElement) {
            for (Element element3 : MoreElements.asExecutable(element).getParameters()) {
                findAnnotatedElements(element3, immutableSet, builder);
            }
        }
        UnmodifiableIterator<TypeElement> it = immutableSet.iterator();
        while (it.hasNext()) {
            TypeElement next = it.next();
            if (isAnnotationPresent(element, next)) {
                builder.put((ImmutableSetMultimap.Builder<TypeElement, Element>) next, (TypeElement) element);
            }
        }
    }

    public static TypeElement getEnclosingType(Element element) {
        return (TypeElement) element.accept(new SimpleElementVisitor8<TypeElement, Void>() { // from class: com.google.auto.common.BasicAnnotationProcessor.1
            public TypeElement visitType(TypeElement typeElement, Void r2) {
                return typeElement;
            }

            public TypeElement defaultAction(Element element2, Void r2) {
                return (TypeElement) element2.getEnclosingElement().accept(this, r2);
            }

            public TypeElement visitPackage(PackageElement packageElement, Void r2) {
                throw new IllegalArgumentException();
            }
        }, (Object) null);
    }

    private ImmutableSet<TypeElement> getSupportedAnnotationTypeElements() {
        Preconditions.checkState(this.steps != null);
        return (ImmutableSet) this.steps.stream().flatMap(new dgc(this, 1)).collect(MoreStreams.toImmutableSet());
    }

    private ImmutableSetMultimap<TypeElement, Element> indexByAnnotation(Set<ElementName> set, ImmutableSet<TypeElement> immutableSet) {
        ImmutableSetMultimap.Builder builder = ImmutableSetMultimap.builder();
        for (ElementName elementName : set) {
            Optional<? extends Element> element = elementName.getElement(this.elements);
            if (element.isPresent()) {
                findAnnotatedElements((Element) element.get(), immutableSet, builder);
            }
        }
        return builder.build();
    }

    private static boolean isAnnotationPresent(Element element, TypeElement typeElement) {
        return element.getAnnotationMirrors().stream().anyMatch(new Predicate(typeElement) { // from class: com.oplus.aiunit.vision.wy1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TypeElement f11902a;

            {
                this.f11902a = r1;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return BasicAnnotationProcessor.lambda$isAnnotationPresent$2(this.f11902a, (AnnotationMirror) obj);
            }
        });
    }

    public /* synthetic */ Stream lambda$getSupportedAnnotationTypeElements$0(Step step) {
        return getSupportedAnnotationTypeElements(step).stream();
    }

    public static /* synthetic */ Stream lambda$getSupportedAnnotationTypes$1(Step step) {
        return step.annotations().stream();
    }

    public static /* synthetic */ boolean lambda$isAnnotationPresent$2(TypeElement typeElement, AnnotationMirror annotationMirror) {
        return MoreTypes.asTypeElement(annotationMirror.getAnnotationType()).equals(typeElement);
    }

    public static /* synthetic */ void lambda$toClassNameKeyedMultimap$3(ImmutableSetMultimap.Builder builder, TypeElement typeElement, Collection collection) {
        builder.putAll((ImmutableSetMultimap.Builder) typeElement.getQualifiedName().toString(), (Iterable) collection);
    }

    private String processingErrorMessage(String str) {
        return String.format("[%s:MiscError] %s was unable to process %s because not all of its dependencies could be resolved. Check for compilation errors or a circular dependency with generated code.", getClass().getSimpleName(), getClass().getCanonicalName(), str);
    }

    private void reportMissingElements(Set<ElementName> set) {
        String str;
        for (ElementName elementName : set) {
            Optional<? extends Element> element = elementName.getElement(this.elements);
            if (element.isPresent()) {
                Messager messager = this.messager;
                Diagnostic.Kind kind = Diagnostic.Kind.ERROR;
                String valueOf = String.valueOf(Ascii.toLowerCase(((Element) element.get()).getKind().name()));
                if (valueOf.length() != 0) {
                    str = "this ".concat(valueOf);
                } else {
                    str = new String("this ");
                }
                messager.printMessage(kind, processingErrorMessage(str), (Element) element.get());
            } else {
                this.messager.printMessage(Diagnostic.Kind.ERROR, processingErrorMessage(elementName.name()));
            }
        }
    }

    private static ImmutableSetMultimap<String, Element> toClassNameKeyedMultimap(SetMultimap<TypeElement, Element> setMultimap) {
        ImmutableSetMultimap.Builder builder = ImmutableSetMultimap.builder();
        setMultimap.asMap().forEach(new BiConsumer() { // from class: com.oplus.aiunit.vision.uy1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                BasicAnnotationProcessor.lambda$toClassNameKeyedMultimap$3(ImmutableSetMultimap.Builder.this, (TypeElement) obj, (Collection) obj2);
            }
        });
        return builder.build();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00a4, code lost:
        if (com.google.auto.common.SuperficialValidation.validateElement(r8) != false) goto L_0x00a9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b3 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ac A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.google.common.collect.ImmutableSetMultimap<javax.lang.model.element.TypeElement, javax.lang.model.element.Element> validElements(javax.annotation.processing.RoundEnvironment r11) {
        /*
            r10 = this;
            java.util.Set<com.google.auto.common.BasicAnnotationProcessor$ElementName> r0 = r10.deferredElementNames
            com.google.common.collect.ImmutableSet r0 = com.google.common.collect.ImmutableSet.copyOf(r0)
            java.util.Set<com.google.auto.common.BasicAnnotationProcessor$ElementName> r1 = r10.deferredElementNames
            r1.clear()
            com.google.common.collect.ImmutableSetMultimap$Builder r1 = com.google.common.collect.ImmutableSetMultimap.builder()
            com.google.common.collect.UnmodifiableIterator r0 = r0.iterator()
        L_0x0013:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x003f
            java.lang.Object r2 = r0.next()
            com.google.auto.common.BasicAnnotationProcessor$ElementName r2 = (com.google.auto.common.BasicAnnotationProcessor.ElementName) r2
            javax.lang.model.util.Elements r3 = r10.elements
            com.google.common.base.Optional r3 = r2.getElement(r3)
            boolean r4 = r3.isPresent()
            if (r4 == 0) goto L_0x0039
            java.lang.Object r2 = r3.get()
            javax.lang.model.element.Element r2 = (javax.lang.model.element.Element) r2
            com.google.common.collect.ImmutableSet r3 = r10.getSupportedAnnotationTypeElements()
            findAnnotatedElements(r2, r3, r1)
            goto L_0x0013
        L_0x0039:
            java.util.Set<com.google.auto.common.BasicAnnotationProcessor$ElementName> r3 = r10.deferredElementNames
            r3.add(r2)
            goto L_0x0013
        L_0x003f:
            com.google.common.collect.ImmutableSetMultimap r0 = r1.build()
            com.google.common.collect.ImmutableSetMultimap$Builder r1 = com.google.common.collect.ImmutableSetMultimap.builder()
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            com.google.common.collect.ImmutableSet r3 = r10.getSupportedAnnotationTypeElements()
            com.google.common.collect.UnmodifiableIterator r3 = r3.iterator()
        L_0x0054:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00b9
            java.lang.Object r4 = r3.next()
            javax.lang.model.element.TypeElement r4 = (javax.lang.model.element.TypeElement) r4
            java.util.Set r5 = r11.getElementsAnnotatedWith(r4)
            com.google.common.collect.ImmutableSet r6 = r0.get(r4)
            com.google.common.collect.Sets$SetView r5 = com.google.common.collect.Sets.union(r5, r6)
            com.google.common.collect.UnmodifiableIterator r5 = r5.iterator()
        L_0x0070:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0054
            java.lang.Object r6 = r5.next()
            javax.lang.model.element.Element r6 = (javax.lang.model.element.Element) r6
            com.google.auto.common.BasicAnnotationProcessor$ElementName r7 = com.google.auto.common.BasicAnnotationProcessor.ElementName.forAnnotatedElement(r6)
            boolean r8 = r2.contains(r7)
            if (r8 != 0) goto L_0x00a9
            java.util.Set<com.google.auto.common.BasicAnnotationProcessor$ElementName> r8 = r10.deferredElementNames
            boolean r8 = r8.contains(r7)
            if (r8 != 0) goto L_0x00a7
            javax.lang.model.element.ElementKind r8 = r6.getKind()
            javax.lang.model.element.ElementKind r9 = javax.lang.model.element.ElementKind.PACKAGE
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x009c
            r8 = r6
            goto L_0x00a0
        L_0x009c:
            javax.lang.model.element.TypeElement r8 = getEnclosingType(r6)
        L_0x00a0:
            boolean r8 = com.google.auto.common.SuperficialValidation.validateElement(r8)
            if (r8 == 0) goto L_0x00a7
            goto L_0x00a9
        L_0x00a7:
            r8 = 0
            goto L_0x00aa
        L_0x00a9:
            r8 = 1
        L_0x00aa:
            if (r8 == 0) goto L_0x00b3
            r1.put(r4, r6)
            r2.add(r7)
            goto L_0x0070
        L_0x00b3:
            java.util.Set<com.google.auto.common.BasicAnnotationProcessor$ElementName> r6 = r10.deferredElementNames
            r6.add(r7)
            goto L_0x0070
        L_0x00b9:
            com.google.common.collect.ImmutableSetMultimap r10 = r1.build()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.auto.common.BasicAnnotationProcessor.validElements(javax.annotation.processing.RoundEnvironment):com.google.common.collect.ImmutableSetMultimap");
    }

    public final synchronized void init(ProcessingEnvironment processingEnvironment) {
        BasicAnnotationProcessor.super.init(processingEnvironment);
        this.elements = processingEnvironment.getElementUtils();
        this.messager = processingEnvironment.getMessager();
        this.steps = ImmutableList.copyOf(steps());
    }

    @Deprecated
    public Iterable<? extends ProcessingStep> initSteps() {
        throw new AssertionError("If steps() is not implemented, initSteps() must be.");
    }

    public void postRound(RoundEnvironment roundEnvironment) {
        if (!roundEnvironment.processingOver()) {
            postProcess();
        }
    }

    public final boolean process(Set<? extends TypeElement> set, RoundEnvironment roundEnvironment) {
        boolean z = true;
        Preconditions.checkState(this.elements != null);
        Preconditions.checkState(this.messager != null);
        if (this.steps == null) {
            z = false;
        }
        Preconditions.checkState(z);
        if (roundEnvironment.processingOver()) {
            postRound(roundEnvironment);
            if (!roundEnvironment.errorRaised()) {
                reportMissingElements(ImmutableSet.builder().addAll((Iterable) this.deferredElementNames).addAll((Iterable) this.elementsDeferredBySteps.values()).build());
            }
            return false;
        }
        process(validElements(roundEnvironment));
        postRound(roundEnvironment);
        return false;
    }

    public Iterable<? extends Step> steps() {
        return Iterables.transform(initSteps(), new vy1());
    }

    public final ImmutableSet<String> getSupportedAnnotationTypes() {
        Preconditions.checkState(this.steps != null);
        return (ImmutableSet) this.steps.stream().flatMap(new fgc(1)).collect(MoreStreams.toImmutableSet());
    }

    private ImmutableSet<TypeElement> getSupportedAnnotationTypeElements(Step step) {
        Stream<String> stream = step.annotations().stream();
        Elements elements = this.elements;
        Objects.requireNonNull(elements);
        return (ImmutableSet) stream.map(new Function(elements) { // from class: com.oplus.aiunit.vision.sy1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Elements f10130a;

            {
                this.f10130a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f10130a.getTypeElement((String) obj);
            }
        }).filter(new ty1()).collect(MoreStreams.toImmutableSet());
    }

    private void process(ImmutableSetMultimap<TypeElement, Element> immutableSetMultimap) {
        UnmodifiableIterator<? extends Step> it = this.steps.iterator();
        while (it.hasNext()) {
            Step step = (Step) it.next();
            ImmutableSet<TypeElement> supportedAnnotationTypeElements = getSupportedAnnotationTypeElements(step);
            ImmutableSetMultimap build = new ImmutableSetMultimap.Builder().putAll((Multimap) indexByAnnotation(this.elementsDeferredBySteps.get((SetMultimap<Step, ElementName>) step), supportedAnnotationTypeElements)).putAll((Multimap) Multimaps.filterKeys((SetMultimap) immutableSetMultimap, Predicates.in(supportedAnnotationTypeElements))).build();
            if (build.isEmpty()) {
                this.elementsDeferredBySteps.removeAll((Object) step);
            } else {
                this.elementsDeferredBySteps.replaceValues((SetMultimap<Step, ElementName>) step, Iterables.transform(step.process(toClassNameKeyedMultimap(build)), new a()));
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class ProcessingStepAsStep implements Step {
        private final ImmutableMap<String, Class<? extends Annotation>> annotationsByName;
        private final ProcessingStep processingStep;

        public ProcessingStepAsStep(ProcessingStep processingStep) {
            this.processingStep = processingStep;
            this.annotationsByName = (ImmutableMap) processingStep.annotations().stream().collect(MoreStreams.toImmutableMap(new b(), new c()));
        }

        public static /* synthetic */ String lambda$new$0(Class cls) {
            String canonicalName = cls.getCanonicalName();
            Objects.requireNonNull(canonicalName);
            return canonicalName;
        }

        public /* synthetic */ void lambda$toClassKeyedMultimap$2(ImmutableSetMultimap.Builder builder, String str, Collection collection) {
            Class<? extends Annotation> cls = this.annotationsByName.get(str);
            if (cls != null) {
                builder.putAll((ImmutableSetMultimap.Builder) cls, (Iterable) collection);
            }
        }

        private ImmutableSetMultimap<Class<? extends Annotation>, Element> toClassKeyedMultimap(SetMultimap<String, Element> setMultimap) {
            ImmutableSetMultimap.Builder builder = ImmutableSetMultimap.builder();
            setMultimap.asMap().forEach(new d(this, builder));
            return builder.build();
        }

        @Override // com.google.auto.common.BasicAnnotationProcessor.Step
        public Set<String> annotations() {
            return this.annotationsByName.keySet();
        }

        @Override // com.google.auto.common.BasicAnnotationProcessor.Step
        public Set<? extends Element> process(ImmutableSetMultimap<String, Element> immutableSetMultimap) {
            return this.processingStep.process(toClassKeyedMultimap(immutableSetMultimap));
        }

        public static /* synthetic */ Class lambda$new$1(Class cls) {
            return cls;
        }
    }

    @Deprecated
    public void postProcess() {
    }
}
