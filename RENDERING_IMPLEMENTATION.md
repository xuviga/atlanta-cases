# Реализация современного рендеринга моделей

## Обзор

Реализован полноценный современный рендеринг 3D моделей для Minecraft 1.21.1 Forge. Система включает:
- Модели на основе `ModelPart`
- Регистрация через `LayerDefinition`
- Рендеринг через `PoseStack` и `VertexConsumer`
- 3D анимация предметов в GUI

## Созданные файлы

### 1. Модели
#### `/src/main/java/ru/will0376/cases/model/ModelItemCase.java`
- Модель кейса для отображения в GUI
- Содержит 11 частей: корпус, замки, ручки, вертикальные и горизонтальные панели
- Использует `ModelPart` для каждой части
- Метод `createBodyLayer()` создает структуру модели
- Метод `renderToBuffer()` отрисовывает модель

**Ключевые особенности:**
```java
public static LayerDefinition createBodyLayer() {
    // Определение геометрии модели
    MeshDefinition meshdefinition = new MeshDefinition();
    PartDefinition partdefinition = meshdefinition.getRoot();
    
    // Добавление частей модели с координатами и размерами
    partdefinition.addOrReplaceChild("case_main",
        CubeListBuilder.create()
            .texOffs(0, 35)
            .addBox(-15.0F, -7.0F, -8.0F, 30, 14, 16),
        PartPose.offset(0.0F, 18.0F, 0.0F));
    // ... другие части
    
    return LayerDefinition.create(meshdefinition, 128, 128);
}
```

#### `/src/main/java/ru/will0376/cases/model/ModelGuiCase.java`
- Модель для экрана открытия кейса
- Содержит анимированные элементы: заборы (fences), панели, блоки
- Поддерживает анимацию через offset параметры в `renderToBuffer()`
- 21 часть модели с различными трансформациями

**Особенности анимации:**
```java
public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, 
                          int packedLight, int packedOverlay,
                          float fenceOffset, float numOffset) {
    // Рендеринг с анимацией смещения
    poseStack.pushPose();
    poseStack.translate(0.0F, fenceOffset, 0.0F);
    // Рендер частей...
    poseStack.popPose();
}
```

### 2. Система регистрации

#### `/src/main/java/ru/will0376/cases/client/ModModelLayers.java`
- Определяет `ModelLayerLocation` для каждой модели
- Используется для регистрации в Forge event bus

```java
public static final ModelLayerLocation ITEM_CASE = new ModelLayerLocation(
    ResourceLocation.fromNamespaceAndPath(Cases.MOD_ID, "item_case"), "main");
```

#### `/src/main/java/ru/will0376/cases/client/ModelRegistry.java`
- Обработчик события `RegisterLayerDefinitions`
- Регистрирует обе модели при загрузке клиента

```java
@SubscribeEvent
public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
    event.registerLayerDefinition(ModModelLayers.ITEM_CASE, ModelItemCase::createBodyLayer);
    event.registerLayerDefinition(ModModelLayers.GUI_CASE, ModelGuiCase::createBodyLayer);
}
```

### 3. Утилиты рендеринга

#### `/src/main/java/ru/will0376/cases/client/RenderHelper.java`
Центральный класс для всех операций рендеринга в GUI.

**Основные методы:**

##### `renderCaseModel()`
Отрисовывает 3D модель кейса в GUI с вращением:
```java
public static void renderCaseModel(GuiGraphics graphics, int x, int y, 
                                   float rotation, ResourceLocation texture)
```
- Автоматическая инициализация моделей
- Применение вращения и масштабирования
- Использование правильного `RenderType`

##### `renderGuiCaseModel()`
Отрисовывает анимированную модель GUI кейса:
```java
public static void renderGuiCaseModel(PoseStack poseStack, ResourceLocation texture,
                                     float fenceOffset, float numOffset)
```
- Поддержка анимации через offset параметры
- Используется в экране открытия кейса

##### `render3DItem()`
Отрисовывает предмет в 3D с произвольным вращением:
```java
public static void render3DItem(GuiGraphics graphics, ItemStack itemStack, 
                                int x, int y, float scale, 
                                float rotationX, float rotationY, float rotationZ)
```
- Полный контроль над вращением по всем осям
- Масштабирование
- Правильное освещение

**Пример использования:**
```java
// В GUI классе
RenderHelper.render3DItem(
    graphics, itemStack, 
    x, y,
    2.5F,           // Масштаб
    8.0F,           // Наклон X
    rotation,       // Вращение Y (анимация)
    180.0F          // Переворот Z
);
```

### 4. Обновленные GUI классы

#### `/src/main/java/ru/will0376/cases/gui/MPGui.java`
Базовый класс для всех GUI, обновлен для использования нового рендеринга:

```java
protected void draw3DCase(int x, int y, String textureName, float rotation) {
    ResourceLocation texture = getCaseTexture(textureName);
    if (texture != null && guiGraphics != null) {
        RenderHelper.renderCaseModel(guiGraphics, x, y, rotation, texture);
    }
}

protected void draw3DGuiItem(ItemStack itemStack, float x, float y, float scale) {
    if (guiGraphics == null || itemStack.isEmpty()) return;
    RenderHelper.render3DItem(
        guiGraphics, itemStack, (int)x, (int)y, scale,
        -11.0F, 160.0F, 180.0F
    );
}
```

#### `/src/main/java/ru/will0376/cases/gui/GuiCaseView.java`
Экран просмотра и открытия кейса - использует 3D рендеринг для:
- Отображения кейса с вращением
- Анимации предметов при прокрутке
- Анимации выигрышного предмета

#### `/src/main/java/ru/will0376/cases/gui/GuiCaseWon.java`
Экран выигрыша - отображает 3D анимированный предмет:
```java
RenderHelper.render3DItem(
    graphics, itemStack, 
    this.width / 2, this.height / 2 - 20,
    2.5F,
    8.0F,
    this.animation + 90.0F,
    180.0F
);
```

### 5. Локализация

Добавлены файлы локализации:
- `/src/main/resources/assets/cases/lang/en_us.json`
- `/src/main/resources/assets/cases/lang/ru_ru.json`

Ключи для клавиш управления.

## Технические детали

### Система координат
- **X**: Горизонтальная ось (лево-право)
- **Y**: Вертикальная ось (верх-низ)
- **Z**: Глубина (ближе-дальше)

### Вращение
Углы в градусах, преобразуются в радианы через `Math.toRadians()`:
- **Rotation X**: Наклон вперед/назад
- **Rotation Y**: Вращение вокруг вертикальной оси
- **Rotation Z**: Крен влево/вправо

### PoseStack
Используется для трансформаций:
```java
poseStack.pushPose();              // Сохранить текущее состояние
poseStack.translate(x, y, z);      // Переместить
poseStack.scale(sx, sy, sz);       // Масштабировать
poseStack.mulPose(quaternion);     // Повернуть
// ... рендеринг ...
poseStack.popPose();               // Восстановить состояние
```

### VertexConsumer
Получается из `MultiBufferSource`:
```java
MultiBufferSource.BufferSource bufferSource = 
    Minecraft.getInstance().renderBuffers().bufferSource();
RenderType renderType = RenderType.entityCutout(texture);
VertexConsumer vertexConsumer = bufferSource.getBuffer(renderType);
```

### RenderType
Используется `RenderType.entityCutout()` для моделей с прозрачностью.

### Освещение
- `packedLight = 15728880`: Максимальное освещение (15 << 20 | 15 << 4)
- `packedOverlay = 655360`: Без наложений

## Преимущества реализации

1. **Производительность**: Модели кэшируются и создаются один раз
2. **Гибкость**: Легко изменить геометрию, добавить части
3. **Анимация**: Поддержка сложных анимаций через offset и rotation
4. **Совместимость**: Использует только Forge API, без внешних зависимостей
5. **Расширяемость**: Легко добавить новые модели через тот же механизм

## Использование в игре

### Отображение кейса
```java
// В методе render() GUI класса
draw3DCase(x, y, "case_name", rotation);
```

### Отображение предмета
```java
// Статичный предмет
draw3DGuiItem(itemStack, x, y, 1.0F);

// Вращающийся предмет
RenderHelper.render3DItem(graphics, itemStack, x, y, 2.0F,
    0.0F, animationAngle, 180.0F);
```

### Анимация
```java
// Обновление угла вращения
if (this.animation >= 360.0F) {
    this.animation = 0.0F;
} else {
    this.animation += delta;  // delta - время между кадрами
}
```

## Потенциальные улучшения

1. **Кэширование текстур**: Загрузка текстур из URL с кэшированием
2. **Дополнительные эффекты**: Частицы, свечение, тени
3. **Оптимизация**: Frustum culling для невидимых моделей
4. **Редактор моделей**: GUI инструмент для создания новых моделей
5. **Экспорт/импорт**: Поддержка других форматов моделей

## Тестирование

Для тестирования рендеринга:
1. Запустите игру
2. Откройте меню кейсов (F8)
3. Проверьте отображение 3D кейсов
4. Откройте кейс и проверьте анимацию
5. Проверьте экран выигрыша с вращающимся предметом

## Отладка

Если модели не отображаются:
1. Проверьте `RenderHelper.initModels()` вызывается
2. Убедитесь, что текстуры существуют
3. Проверьте логи на ошибки регистрации моделей
4. Убедитесь, что `ModelRegistry` правильно зарегистрирован

## Заключение

Реализация полностью функциональна и готова к использованию. Система рендеринга следует лучшим практикам Forge 1.21.1 и обеспечивает отличную производительность и визуальное качество.
