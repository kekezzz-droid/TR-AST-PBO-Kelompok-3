# Step-by-Step: Building Any NetBeans Swing View (Generic Guide)

This document is a reusable procedure for creating or repairing **any** Java Swing view
in this project, not only the Customer page.

It applies to files such as:

```text
src/view/customer.java   + src/view/customer.form
src/view/transaksi.java  + src/view/transaksi.form
src/view/layanan.java    + src/view/layanan.form
src/view/riwayat.java    + src/view/riwayat.form
```

The Customer view is the reference implementation, but the procedure below uses generic
placeholders so another agent can apply it to `transaksi`, `layanan`, `riwayat`, or any
new view.

The main requirement is:

> Create the containers first, then the controls, then the layout, then the `.form`
> metadata. Do not place controls directly on the frame when they belong inside a panel.

---

## 1. What This Guide Guarantees

Following this guide produces a view that:

1. has a valid `.java` + `.form` pair,
2. is visible in NetBeans **Design** view,
3. uses only standard `javax.swing` components,
4. uses `JPanel` for every grouping container,
5. uses NetBeans-style `GroupLayout`,
6. has no custom painted components or custom colors,
7. compiles and can be extended with custom logic safely.

The guide is intentionally written as a recipe. Follow the order. Do not skip the
Design-tab verification.

---

## 2. Non-Negotiable Rules

### 2.1 The `.java` and `.form` files are a pair

```text
ViewName.java
ViewName.form
```

Both files must:

- be in the same package folder,
- have exactly the same base name,
- be encoded as UTF-8,
- describe the same component tree.

Examples:

```text
src/view/transaksi.java
src/view/transaksi.form
```

NetBeans builds the Design view from the `.form` file, not from `initComponents()` in
the Java source.

Therefore:

- A perfect Java file with a missing/empty `.form` shows a blank Design view.
- An invalid `.form` can fail to open in Design view.
- If you edit the design in NetBeans, NetBeans may regenerate the guarded Java code from
  the `.form`.
- If you manually edit `.form`, keep the Java code consistent enough to compile.

### 2.2 Use only standard Swing components

Allowed:

```text
JPanel
JLabel
JTextField
JButton
JSeparator
JScrollPane
JTable
JTabbedPane
JComboBox
JTextArea
JCheckBox
JRadioButton
JList
JTree
JProgressBar
JSpinner
JSlider
JPasswordField
JFormattedTextField
```

Not allowed for this task:

```text
RoundedPanel
RoundedButton
SectionPanel
PlaceholderTextField
custom paintComponent classes
custom table renderers that paint icons/colors
```

If a new grouping container is required, use a plain `JPanel`.

### 2.3 No custom styling

Do not add:

- custom background colors,
- custom foreground colors,
- rounded/custom-painted borders,
- custom fonts unless the user explicitly asks,
- custom icons unless the user explicitly asks.

Standard `TitledBorder` and `LineBorder` are acceptable because they are stock Swing.
The default Look and Feel is acceptable.

### 2.4 Use GroupLayout

Use NetBeans Free Design / `GroupLayout`. Do not use `setLayout(null)` for this project.

### 2.5 Never edit only one side

If the visual structure changes, update both:

- `.form` metadata,
- `.java` generated code.

If a component is added, removed, or renamed, update every occurrence.

---

## 3. Mandatory Creation Order

This is the order to follow for every new view.

### Step 1 — Define the view

Decide:

```text
Class name:        ViewName
Package:           view
Files:             src/view/ViewName.java
                   src/view/ViewName.form
Frame title:       ...
Root panel:        panelUtama
Main sections:     ...
Controls:          ...
```

### Step 2 — Create the `.java` and `.form` pair

Create both files before adding any controls.

For example, for a transaction view:

```text
src/view/transaksi.java
src/view/transaksi.form
```

### Step 3 — Create the root `JPanel` first

The root `JPanel` is the only direct child of the frame content pane.

Typical names:

```text
panelUtama
rootPanel
mainPanel
```

Create it first in Java and in the form metadata.

### Step 4 — Create the main section `JPanel`s second

Examples:

```text
sidebar
content
headerPanel
footerPanel
```

A common layout uses:

```text
panelUtama
├── sidebar      (JPanel)
└── content      (JPanel)
```

Create these panels before creating labels, text fields, buttons, or tables.
Why: the panel is the parent. Its existence determines where controls will be added and
which GroupLayout must include them.

### Step 5 — Create sub-section `JPanel`s third

Examples:

```text
panelPelanggan
panelKendaraan
panelPaket
panelPesanan
panelData
panelForm
```

These panels group related controls inside `content`.

Create all required panels before adding the controls.

### Step 6 — Create controls fourth

Only after the containers exist:

```text
JLabel
JTextField
JButton
JSeparator
JScrollPane
JTable
JComboBox
JTextArea
```

Add each control to its immediate parent `JPanel`.

### Step 7 — Set properties and names

For each component:

- give a meaningful variable name,
- set text/caption,
- set table model/columns,
- set border if needed,
- set alignment if needed.

### Step 8 — Build GroupLayouts from the inside out

Start with the innermost `JPanel`:

1. layout its controls,
2. then layout its parent panel,
3. then layout the root panel,
4. then layout the frame content pane.

Never try to design the outermost layout before the child panels have their own layout.

### Step 9 — Add the root panel to the frame

At the end of `initComponents()`:

```java
javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
getContentPane().setLayout(layout);
layout.setHorizontalGroup(
    layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
);
layout.setVerticalGroup(
    layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, 690, Short.MAX_VALUE)
);
pack();
```

### Step 10 — Mirror everything into `.form`

For every Java component and layout call, update the `.form`:

- `<SubComponents>` for the hierarchy,
- horizontal `<DimensionLayout dim="0">`,
- vertical `<DimensionLayout dim="1">`,
- component IDs and names.

### Step 11 — Add custom logic outside generated code

Keep logic after:

```java
//GEN-END:initComponents
```

Use the constructor:

```java
public ViewName() {
    initComponents();
    siapkanTampilan();
}
```

### Step 12 — Validate

Required:

- XML is well-formed,
- all layout IDs exist,
- Java compiles,
- NetBeans Design tab opens and shows the components.

Do not report completion before checking the Design tab.

---

## 4. Fill the View Specification First

Before writing code or XML, fill this template. It prevents structural mistakes.

```text
View class:              ViewName
Package:                 view
Java file:               src/view/ViewName.java
Form file:               src/view/ViewName.form
Frame title:             ...
Preferred content size:  1000 x 690   (or required size)

Root panel:              panelUtama
Main panels:             ...
Section panels:          ...
Controls per section:    ...
Tables and columns:      ...
Buttons and behavior:    ...
Custom logic:            ...
```

### 4.1 Component tree template

Use this as the base:

```text
ViewName (JFrame)
└── panelUtama (JPanel)
    ├── sidebar (JPanel, optional)
    └── content (JPanel)
        ├── headerPanel (JPanel, optional)
        ├── sectionSatu (JPanel)
        │   ├── label...
        │   ├── textField...
        │   └── button...
        └── sectionDua (JPanel)
            ├── searchField...
            └── scrollPane (JScrollPane)
                └── table (JTable)
```

Every visual grouping is a `JPanel`.

### 4.2 Naming rules

Use clear names:

```text
panelUtama
sidebar
content
headerPanel
panelPelanggan
panelKendaraan
panelPaket
panelPesanan
lblJudul
lblNama
txtNama
btnTambah
btnBatal
scrollPelanggan
tabelPelanggan
```

Avoid names like:

```text
jPanel1
jButton2
jTextField3
```

Those names make `.form` and Java maintenance difficult.

---

## 5. Create the `.java` and `.form` Files

### 5.1 Using NetBeans

1. Right-click the `view` package.
2. Choose **New > JFrame Form**.
3. Enter the class name, for example `transaksi`.
4. NetBeans creates:
   - `transaksi.java`
   - `transaksi.form`
5. Do not rename only one file later.
6. Use the Palette to add panels and controls.

### 5.2 Manual creation

Create both files with the same base name.

A new `.form` starts with:

```xml
<?xml version="1.0" encoding="UTF-8" ?>

<Form version="1.3" maxVersion="1.9" type="org.netbeans.modules.form.forminfo.JFrameFormInfo">
  <Properties>
    <Property name="defaultCloseOperation" type="int" value="3"/>
  </Properties>
  <SyntheticProperties>
    <SyntheticProperty name="formSizePolicy" type="int" value="1"/>
    <SyntheticProperty name="generateCenter" type="boolean" value="false"/>
  </SyntheticProperties>
  <AuxValues>
    <AuxValue name="FormSettings_autoResourcing" type="java.lang.Integer" value="0"/>
    <AuxValue name="FormSettings_autoSetComponentName" type="java.lang.Boolean" value="false"/>
    <AuxValue name="FormSettings_generateFQN" type="java.lang.Boolean" value="true"/>
    <AuxValue name="FormSettings_generateMnemonicsCode" type="java.lang.Boolean" value="false"/>
    <AuxValue name="FormSettings_i18nAutoMode" type="java.lang.Boolean" value="false"/>
    <AuxValue name="FormSettings_layoutCodeTarget" type="java.lang.Integer" value="1"/>
    <AuxValue name="FormSettings_listenerGenerationStyle" type="java.lang.Integer" value="3"/>
    <AuxValue name="FormSettings_variablesLocal" type="java.lang.Boolean" value="false"/>
    <AuxValue name="FormSettings_variablesModifier" type="java.lang.Integer" value="2"/>
  </AuxValues>

  <Layout>
    <DimensionLayout dim="0">
      <Group type="103" groupAlignment="0" attributes="0">
          <EmptySpace min="0" pref="400" max="32767" attributes="0"/>
      </Group>
    </DimensionLayout>
    <DimensionLayout dim="1">
      <Group type="103" groupAlignment="0" attributes="0">
          <EmptySpace min="0" pref="300" max="32767" attributes="0"/>
      </Group>
    </DimensionLayout>
  </Layout>
</Form>
```

The empty layout above is only a starting point. It must be replaced with the real root
panel layout.

### 5.3 Java skeleton

```java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

/**
 *
 * @author ...
 */
public class ViewName extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(ViewName.class.getName());

    public ViewName() {
        initComponents();
        siapkanTampilan();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        // components go here
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void siapkanTampilan() {
        // custom logic goes here
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // fields go here
    // End of variables declaration//GEN-END:variables
}
```

---

## 6. Step 1: Create the Root `JPanel`

### 6.1 Java

Inside `initComponents()`:

```java
panelUtama = new javax.swing.JPanel();
```

Add it to the frame content pane at the end:

```java
javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
getContentPane().setLayout(layout);
layout.setHorizontalGroup(
    layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
);
layout.setVerticalGroup(
    layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, 690, Short.MAX_VALUE)
);
pack();
```

### 6.2 `.form`

The top-level `<Layout>` belongs to the frame content pane:

```xml
<Layout>
  <DimensionLayout dim="0">
    <Group type="103" groupAlignment="0" attributes="0">
        <Component id="panelUtama" min="-2" pref="1000" max="32767" attributes="0"/>
    </Group>
  </DimensionLayout>
  <DimensionLayout dim="1">
    <Group type="103" groupAlignment="0" attributes="0">
        <Component id="panelUtama" min="-2" pref="690" max="32767" attributes="0"/>
    </Group>
  </DimensionLayout>
</Layout>
```

`panelUtama` must then appear under root `<SubComponents>`:

```xml
<SubComponents>
  <Container class="javax.swing.JPanel" name="panelUtama">
    ...
  </Container>
</SubComponents>
```

---

## 7. Step 2: Create the Main Section Panels

### 7.1 Typical arrangement

```text
panelUtama
├── sidebar
└── content
```

### 7.2 Java declaration order

Create all `JPanel` containers before adding controls:

```java
panelUtama = new javax.swing.JPanel();
sidebar = new javax.swing.JPanel();
content = new javax.swing.JPanel();
panelSectionSatu = new javax.swing.JPanel();
panelSectionDua = new javax.swing.JPanel();
```

Do not create `lblJudul`, `txtNama`, `btnTambah`, `tabelData`, etc. before the panels
that will own them. If you do, you will have to move them to another parent later in both
Java and `.form`.

### 7.3 Add them to `panelUtama`

`panelUtama` horizontal group:

```text
margin | sidebar fixed width | gap | content fill | margin
```

Java:

```java
javax.swing.GroupLayout panelUtamaLayout = new javax.swing.GroupLayout(panelUtama);
panelUtama.setLayout(panelUtamaLayout);
panelUtamaLayout.setHorizontalGroup(
    panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addGroup(panelUtamaLayout.createSequentialGroup()
        .addContainerGap()
        .addComponent(sidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
        .addComponent(content, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addContainerGap())
);
panelUtamaLayout.setVerticalGroup(
    panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addGroup(panelUtamaLayout.createSequentialGroup()
        .addContainerGap()
        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sidebar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(content, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        .addContainerGap())
);
```

XML:

```xml
<Layout>
  <DimensionLayout dim="0">
    <Group type="103" groupAlignment="0" attributes="0">
        <Group type="102" alignment="0" attributes="0">
            <EmptySpace max="-2" attributes="0"/>
            <Component id="sidebar" min="-2" pref="200" max="-2" attributes="0"/>
            <EmptySpace max="-2" attributes="0"/>
            <Component id="content" min="-2" max="32767" attributes="0"/>
            <EmptySpace max="-2" attributes="0"/>
        </Group>
    </Group>
  </DimensionLayout>
  <DimensionLayout dim="1">
    <Group type="103" groupAlignment="0" attributes="0">
        <Group type="102" alignment="0" attributes="0">
            <EmptySpace max="-2" attributes="0"/>
            <Group type="103" groupAlignment="0" attributes="0">
                <Component id="sidebar" max="32767" attributes="0"/>
                <Component id="content" max="32767" attributes="0"/>
            </Group>
            <EmptySpace max="-2" attributes="0"/>
        </Group>
    </Group>
  </DimensionLayout>
</Layout>
```

Each panel must be declared in the parent's `<SubComponents>`:

```xml
<SubComponents>
  <Container class="javax.swing.JPanel" name="sidebar">
    ...
  </Container>
  <Container class="javax.swing.JPanel" name="content">
    ...
  </Container>
</SubComponents>
```

---

## 8. Step 3: Create Sub-Section Panels Before Their Controls

Suppose the view is `transaksi`. You may need:

```java
panelUtama = new javax.swing.JPanel();
sidebar = new javax.swing.JPanel();
content = new javax.swing.JPanel();
panelPelanggan = new javax.swing.JPanel();
panelKendaraan = new javax.swing.JPanel();
panelPaket = new javax.swing.JPanel();
panelPesanan = new javax.swing.JPanel();
```

Only after those panels exist do you create:

```java
lblJudul = new javax.swing.JLabel();
lblNamaPelanggan = new javax.swing.JLabel();
txtNamaPelanggan = new javax.swing.JTextField();
btnPelangganBaru = new javax.swing.JButton();
...
```

### 8.1 Why containers must come first

GroupLayout requires every component to belong to one parent and one horizontal/vertical
group. If a control is first added to `content` and later moved into `panelPelanggan`,
you must fix:

- the old parent’s `<SubComponents>`,
- the old parent’s horizontal group,
- the old parent’s vertical group,
- the new parent’s `<SubComponents>`,
- the new parent’s horizontal group,
- the new parent’s vertical group,
- the Java `add(...)` call,
- all layout code in Java.

Creating containers first avoids this rework.

### 8.2 Section panel borders

For a section with a plain title:

```java
panelPelanggan.setBorder(javax.swing.BorderFactory.createTitledBorder("Pelanggan"));
```

XML:

```xml
<Property name="border" type="javax.swing.border.Border" editor="org.netbeans.modules.form.editors2.BorderEditor">
  <Border info="org.netbeans.modules.form.compat2.border.TitledBorderInfo">
    <TitledBorder title="Pelanggan"/>
  </Border>
</Property>
```

For a plain outlined panel:

```java
sidebar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
```

XML:

```xml
<Property name="border" type="javax.swing.border.Border" editor="org.netbeans.modules.form.editors2.BorderEditor">
  <Border info="org.netbeans.modules.form.compat2.border.LineBorderInfo">
    <LineBorder/>
  </Border>
</Property>
```

Do not use custom rounded borders.

---

## 9. Step 4: Add Controls to Their Panels

### 9.1 Standard controls

```text
Swing Containers > Panel
Swing Controls > Label
Swing Controls > Text Field
Swing Controls > Button
Swing Controls > Separator
Swing Controls > Table
Swing Containers > Scroll Pane
```

### 9.2 Rules

- Add a control to the most specific `JPanel`, not automatically to `panelUtama`.
- A `JTable` must go inside a `JScrollPane`.
- A `JScrollPane` can be placed directly inside a `JPanel`.
- Do not use absolute positions.
- Do not add custom cell renderers that paint icons.
- Give every control a meaningful variable name.

### 9.3 Example: text field section

Java:

```java
panelPelanggan = new javax.swing.JPanel();
lblNama = new javax.swing.JLabel();
txtNama = new javax.swing.JTextField();
btnTambah = new javax.swing.JButton();
```

`panelPelanggan` owns these controls. The parent `content` owns `panelPelanggan`.

`.form` hierarchy:

```xml
<Container class="javax.swing.JPanel" name="content">
  ...
  <SubComponents>
    <Container class="javax.swing.JPanel" name="panelPelanggan">
      ...
      <SubComponents>
        <Component class="javax.swing.JLabel" name="lblNama">
          ...
        </Component>
        <Component class="javax.swing.JTextField" name="txtNama"/>
        <Component class="javax.swing.JButton" name="btnTambah">
          ...
        </Component>
      </SubComponents>
    </Container>
  </SubComponents>
</Container>
```

---

## 10. GroupLayout: The Complete Mental Model

### 10.1 Each container has two dimensions

```text
Horizontal group: controls layout left-to-right.
Vertical group:   controls layout top-to-bottom.
```

Every direct child must appear in both.

### 10.2 Java/XML mapping reference

| Java GroupLayout | `.form` XML |
|---|---|
| `createParallelGroup(...)` | `<Group type="103" ...>` |
| `createSequentialGroup()` | `<Group type="102" ...>` |
| `Alignment.LEADING` | `groupAlignment="0"` / `alignment="0"` |
| `Alignment.CENTER` | `1` |
| `Alignment.TRAILING` | `2` |
| `Alignment.BASELINE` | `3` |
| `addContainerGap()` | `<EmptySpace max="-2"/>` |
| `addPreferredGap(RELATED)` | `<EmptySpace max="-2"/>` |
| `addPreferredGap(UNRELATED)` | usually `<EmptySpace type="unrelated" max="-2"/>` |
| `addGap(0, 0, Short.MAX_VALUE)` | `<EmptySpace min="0" pref="0" max="32767"/>` |
| `DEFAULT_SIZE` | `-2` |
| `Short.MAX_VALUE` | `32767` |
| non-resizable parallel group | `max="-2"` on `<Group>` |
| resizable parallel group | no `max` or `max="32767"` |

### 10.3 Component size attributes

```xml
<Component id="c" min="-2" max="-2"/>
```

Default minimum, default preferred, default maximum.

```xml
<Component id="c" pref="200" max="32767"/>
```

Preferred 200, may grow.

```xml
<Component id="c" max="32767"/>
```

May fill available space.

### 10.4 Pattern 1: Vertical stack

Use for a sidebar, a form column, or a section list.

```java
panelLayout.setVerticalGroup(
    panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addGroup(panelLayout.createSequentialGroup()
        .addContainerGap()
        .addComponent(lblJudul)
        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
        .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
        .addComponent(btnTambah)
        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
);
```

Equivalent XML:

```xml
<Group type="103" groupAlignment="0" attributes="0">
  <Group type="102" alignment="0" attributes="0">
      <EmptySpace max="-2" attributes="0"/>
      <Component id="lblJudul" min="-2" max="-2" attributes="0"/>
      <EmptySpace max="-2" attributes="0"/>
      <Component id="txtNama" min="-2" max="-2" attributes="0"/>
      <EmptySpace max="-2" attributes="0"/>
      <Component id="btnTambah" min="-2" max="-2" attributes="0"/>
      <EmptySpace max="32767" attributes="0"/>
  </Group>
</Group>
```

### 10.5 Pattern 2: Horizontal row

Use for labels and fields on one row.

```java
panelLayout.setHorizontalGroup(
    panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addGroup(panelLayout.createSequentialGroup()
        .addContainerGap()
        .addComponent(lblNama)
        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
        .addComponent(txtNama, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
        .addContainerGap())
);
```

XML:

```xml
<Group type="103" groupAlignment="0" attributes="0">
  <Group type="102" alignment="0" attributes="0">
      <EmptySpace max="-2" attributes="0"/>
      <Component id="lblNama" min="-2" max="-2" attributes="0"/>
      <EmptySpace max="-2" attributes="0"/>
      <Component id="txtNama" pref="220" max="32767" attributes="0"/>
      <EmptySpace max="-2" attributes="0"/>
  </Group>
</Group>
```

### 10.6 Pattern 3: Several columns with baseline alignment

Use for a form with two or three columns.

Horizontal group:

```java
panelLayout.setHorizontalGroup(
    panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addGroup(panelLayout.createSequentialGroup()
        .addContainerGap()
        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
            .addComponent(lblNama)
            .addComponent(txtNama, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE))
        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
            .addComponent(lblTelepon)
            .addComponent(txtTelepon, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblAlamat)
            .addComponent(txtAlamat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        .addContainerGap())
);
```

Vertical group:

```java
panelLayout.setVerticalGroup(
    panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addGroup(panelLayout.createSequentialGroup()
        .addContainerGap()
        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblNama)
            .addComponent(lblTelepon)
            .addComponent(lblAlamat))
        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
);
```

Note: use `Alignment.BASELINE` for fields on one row. The corresponding XML group
attribute is `groupAlignment="3"`.

### 10.7 Pattern 4: Centered row

Use for a search bar.

```java
panelLayout.setHorizontalGroup(
    panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
    .addGroup(panelLayout.createSequentialGroup()
        .addGap(0, 0, Short.MAX_VALUE)
        .addComponent(lblCari)
        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
        .addGap(0, 0, Short.MAX_VALUE))
);
```

XML:

```xml
<Group type="102" alignment="0" attributes="0">
    <EmptySpace min="0" pref="0" max="32767" attributes="0"/>
    <Component id="lblCari" min="-2" max="-2" attributes="0"/>
    <EmptySpace max="-2" attributes="0"/>
    <Component id="txtCari" min="-2" pref="300" max="-2" attributes="0"/>
    <EmptySpace min="0" pref="0" max="32767" attributes="0"/>
</Group>
```

### 10.8 Pattern 5: Fill remaining space

Use for a table or scroll pane.

```xml
<Component id="scrollData" max="32767" attributes="0"/>
```

Java:

```java
.addComponent(scrollData, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
```

### 10.9 Pattern 6: Sidebar + content

Horizontal:

```text
margin | sidebar pref 200 | gap | content fill | margin
```

Vertical:

```text
margin | parallel(sidebar fill, content fill) | margin
```

This is the pattern used by the Customer view and can be reused by any page.

---

## 11. Step 5: Add Properties

### 11.1 Labels

```java
lblJudul.setText("Pelanggan");
lblTanggal.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
```

XML:

```xml
<Component class="javax.swing.JLabel" name="lblJudul">
  <Properties>
    <Property name="text" type="java.lang.String" value="Pelanggan"/>
  </Properties>
</Component>
```

Centered label:

```xml
<Property name="horizontalAlignment" type="int" value="0"/>
```

### 11.2 Buttons

```java
btnTambah.setText("Tambahkan");
btnBatal.setText("Batal");
```

XML:

```xml
<Component class="javax.swing.JButton" name="btnTambah">
  <Properties>
    <Property name="text" type="java.lang.String" value="Tambahkan"/>
  </Properties>
</Component>
```

### 11.3 Separators

```java
garis = new javax.swing.JSeparator();
```

XML:

```xml
<Component class="javax.swing.JSeparator" name="garis"/>
```

Give it a fixed preferred height in the vertical group:

```xml
<Component id="garis" min="-2" pref="10" max="-2" attributes="0"/>
```

### 11.4 Titled borders

```java
panelSection.setBorder(javax.swing.BorderFactory.createTitledBorder("Data"));
```

XML:

```xml
<Property name="border" type="javax.swing.border.Border" editor="org.netbeans.modules.form.editors2.BorderEditor">
  <Border info="org.netbeans.modules.form.compat2.border.TitledBorderInfo">
    <TitledBorder title="Data"/>
  </Border>
</Property>
```

### 11.5 Line borders

```java
sidebar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
```

XML:

```xml
<Property name="border" type="javax.swing.border.Border" editor="org.netbeans.modules.form.editors2.BorderEditor">
  <Border info="org.netbeans.modules.form.compat2.border.LineBorderInfo">
    <LineBorder/>
  </Border>
</Property>
```

---

## 12. JTable and JScrollPane

### 12.1 Correct hierarchy

```text
JPanel
└── JScrollPane
    └── JTable
```

Never place `JTable` directly in a `JPanel` without a scroll pane.

### 12.2 Java

```java
scrollData = new javax.swing.JScrollPane();
tabelData = new javax.swing.JTable();

tabelData.setModel(new javax.swing.table.DefaultTableModel(
    new Object [][] {
        {"1", "Contoh", "Data"},
        {"2", "Contoh 2", "Data 2"}
    },
    new String [] {
        "ID", "Nama", "Keterangan"
    }
) {
    boolean[] canEdit = new boolean [] {
        false, false, false
    };

    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return canEdit[columnIndex];
    }
});
scrollData.setViewportView(tabelData);
```

### 12.3 `.form` for scroll pane

```xml
<Container class="javax.swing.JScrollPane" name="scrollData">
  <AuxValues>
    <AuxValue name="autoScrollPane" type="java.lang.Boolean" value="true"/>
  </AuxValues>

  <Layout class="org.netbeans.modules.form.compat2.layouts.support.JScrollPaneSupportLayout"/>
  <SubComponents>
    <Component class="javax.swing.JTable" name="tabelData">
      ...
    </Component>
  </SubComponents>
</Container>
```

### 12.4 `.form` table model

Put data in the `.form` if it should appear in Design view.

```xml
<Property name="model" type="javax.swing.table.TableModel" editor="org.netbeans.modules.form.editors2.TableModelEditor">
  <Table columnCount="3" rowCount="2">
    <Column editable="false" title="ID" type="java.lang.Object">
      <Data value="1"/>
      <Data value="2"/>
    </Column>
    <Column editable="false" title="Nama" type="java.lang.Object">
      <Data value="Contoh"/>
      <Data value="Contoh 2"/>
    </Column>
    <Column editable="false" title="Keterangan" type="java.lang.Object">
      <Data value="Data"/>
      <Data value="Data 2"/>
    </Column>
  </Table>
</Property>
```

Runtime data set in `siapkanTampilan()` does not automatically appear in the Design
preview. Keep the form data representative.

### 12.5 Column widths

```xml
<Property name="columnModel" type="javax.swing.table.TableColumnModel" editor="org.netbeans.modules.form.editors2.TableColumnModelEditor">
  <TableColumnModel selectionModel="0">
    <Column maxWidth="-1" minWidth="-1" prefWidth="40" resizable="true">
      <Title/>
      <Editor/>
      <Renderer/>
    </Column>
    <!-- one Column element per table column -->
  </TableColumnModel>
</Property>
```

Column widths can also be set in logic:

```java
tabelData.getColumnModel().getColumn(0).setPreferredWidth(40);
tabelData.getColumnModel().getColumn(1).setPreferredWidth(160);
```

---

## 13. Step 6: Write the `.form` Metadata

### 13.1 File anatomy

```xml
<?xml version="1.0" encoding="UTF-8" ?>

<Form version="1.3" maxVersion="1.9" type="org.netbeans.modules.form.forminfo.JFrameFormInfo">
  <Properties>
    ...
  </Properties>
  <SyntheticProperties>
    ...
  </SyntheticProperties>
  <AuxValues>
    ...
  </AuxValues>

  <Layout>
    <!-- frame content pane layout -->
  </Layout>

  <SubComponents>
    <!-- root panel and descendants -->
  </SubComponents>
</Form>
```

### 13.2 Frame properties

```xml
<Properties>
  <Property name="defaultCloseOperation" type="int" value="3"/>
  <Property name="title" type="java.lang.String" value="Car Wash - View Name"/>
  <Property name="resizable" type="boolean" value="false"/>
</Properties>
```

### 13.3 Form size policy

```xml
<SyntheticProperty name="formSizePolicy" type="int" value="1"/>
```

With the root panel preferred size set in the root layout, this produces `pack()`.

### 13.4 Container example

```xml
<Container class="javax.swing.JPanel" name="panelSection">
  <Properties>
    <Property name="border" type="javax.swing.border.Border" editor="org.netbeans.modules.form.editors2.BorderEditor">
      <Border info="org.netbeans.modules.form.compat2.border.TitledBorderInfo">
        <TitledBorder title="Section"/>
      </Border>
    </Property>
  </Properties>

  <Layout>
    <DimensionLayout dim="0">
      ...
    </DimensionLayout>
    <DimensionLayout dim="1">
      ...
    </DimensionLayout>
  </Layout>

  <SubComponents>
    ...
  </SubComponents>
</Container>
```

### 13.5 Component example

```xml
<Component class="javax.swing.JLabel" name="lblJudul">
  <Properties>
    <Property name="text" type="java.lang.String" value="Judul"/>
  </Properties>
</Component>
```

### 13.6 Critical `.form` rules

1. `name` == Java variable name.
2. Every layout `id` must match a component/container `name`.
3. Every visual child must be inside the correct parent’s `<SubComponents>`.
4. Every direct child of a GroupLayout container must appear in both dimensions.
5. `JScrollPane` uses `JScrollPaneSupportLayout`, not GroupLayout.
6. Do not leave stale IDs from another form.
7. Do not copy a form without renaming root components and IDs.
8. Keep XML well-formed.

---

## 14. Step 7: Match the Java Generated Code

### 14.1 Generated block

```java
@SuppressWarnings("unchecked")
// <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
private void initComponents() {

    panelUtama = new javax.swing.JPanel();
    sidebar = new javax.swing.JPanel();
    content = new javax.swing.JPanel();
    panelSection = new javax.swing.JPanel();
    lblJudul = new javax.swing.JLabel();
    txtNama = new javax.swing.JTextField();
    btnTambah = new javax.swing.JButton();

    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
    setTitle("Car Wash - View");

    // properties
    // layouts
    // adds

    pack();
}// </editor-fold>//GEN-END:initComponents
```

### 14.2 Variables block

```java
// Variables declaration - do not modify//GEN-BEGIN:variables
private javax.swing.JPanel panelUtama;
private javax.swing.JPanel sidebar;
private javax.swing.JPanel content;
private javax.swing.JPanel panelSection;
private javax.swing.JLabel lblJudul;
private javax.swing.JTextField txtNama;
private javax.swing.JButton btnTambah;
// End of variables declaration//GEN-END:variables
```

### 14.3 Constructor

```java
public ViewName() {
    initComponents();
    siapkanTampilan();
}
```

### 14.4 Main method

```java
public static void main(String args[]) {
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
        logger.log(java.util.logging.Level.SEVERE, null, ex);
    }

    java.awt.EventQueue.invokeLater(() -> new ViewName().setVisible(true));
}
```

### 14.5 Do not keep generated code and form out of sync

Examples of mismatches:

- `.form` says `txtNama` but Java field is `txtNamaLengkap`.
- `.form` has `panelData` but Java never instantiates it.
- Java layout references a component not in `.form`.
- `.form` has a table but no `setViewportView` in Java.
- `.form` has a `TitledBorder` but Java sets a different border.

Fix all mismatches before opening Design view.

---

## 15. Step 8: Add Custom Logic Outside the Guard

Custom logic belongs after the generated block.

### 15.1 Recommended structure

```java
public ViewName() {
    initComponents();
    siapkanTampilan();
}

private void siapkanTampilan() {
    // logic only
}
```

### 15.2 Date and time

```java
lblTanggal.setText(tanggalIndonesia());
lblJam.setText(jamIndonesia());
```

### 15.3 Runtime table model

```java
private DefaultTableModel modelData;

modelData = new DefaultTableModel(
        new Object[][]{
            {"1", "Contoh", "Data"}
        },
        new Object[]{"ID", "Nama", "Keterangan"}) {
    @Override
    public boolean isCellEditable(int baris, int kolom) {
        return false;
    }
};
tabelData.setModel(modelData);
```

### 15.4 Search

```java
TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelData);
tabelData.setRowSorter(sorter);

txtCari.getDocument().addDocumentListener(new DocumentListener() {
    @Override
    public void insertUpdate(DocumentEvent e) {
        filter();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        filter();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        filter();
    }

    private void filter() {
        String teks = txtCari.getText().trim();
        sorter.setRowFilter(teks.isEmpty()
                ? null
                : RowFilter.regexFilter("(?i)" + Pattern.quote(teks)));
    }
});
```

### 15.5 Buttons

```java
btnTambah.addActionListener(e -> tambahData());
btnBatal.addActionListener(e -> bersihkanForm());
```

Use custom logic for listeners unless you intentionally configure them through the
NetBeans event editor.

---

## 16. Worked Adaptation: Creating a `transaksi` View

This section shows how the generic procedure applies to `transaksi`.

### 16.1 Files

```text
src/view/transaksi.java
src/view/transaksi.form
```

The existing `.form` may be an empty placeholder. It must be filled with the real
component tree and layout before Design view will show anything useful.

Do not copy the current `transaksi.java` layout approach blindly: that file currently
uses custom components and absolute positioning (`setLayout(null)` / `setBounds(...)`).
For the plain-view requirement, reuse only the business logic and rebuild the visual
tree with plain `JPanel` containers and `GroupLayout`.

### 16.2 Decide the component tree first

Example plain-Swing structure:

```text
transaksi (JFrame)
└── panelUtama (JPanel)
    ├── sidebar (JPanel)
    │   ├── lblLogo
    │   ├── lblTanggal
    │   ├── lblJam
    │   ├── garis
    │   ├── btnPesan
    │   ├── btnPelanggan
    │   ├── btnPaket
    │   └── btnRiwayat
    └── content (JPanel)
        ├── lblJudul
        ├── panelPelanggan (JPanel)
        │   ├── lblNamaPelanggan
        │   ├── txtNamaPelanggan
        │   └── btnPelangganBaru
        ├── panelKendaraan (JPanel)
        │   ├── lblNomorPolisi
        │   ├── txtNomorPolisi
        │   └── cmbKategori
        ├── panelPaket (JPanel)
        │   ├── lblCariPaket
        │   ├── txtCariPaket
        │   └── scrollLayanan (JScrollPane)
        │       └── tabelLayanan (JTable)
        └── panelPesanan (JPanel)
            ├── scrollPesanan (JScrollPane)
            │   └── tabelPesanan (JTable)
            ├── lblTotal
            ├── lblBayar
            ├── lblKembalian
            └── btnBayar
```

This is only a structural example. Adjust sections and fields to the actual requirements.

### 16.3 Creation order for `transaksi`

```java
panelUtama = new javax.swing.JPanel();
sidebar = new javax.swing.JPanel();
content = new javax.swing.JPanel();
panelPelanggan = new javax.swing.JPanel();
panelKendaraan = new javax.swing.JPanel();
panelPaket = new javax.swing.JPanel();
panelPesanan = new javax.swing.JPanel();

// Only after all panels exist:
lblLogo = new javax.swing.JLabel();
lblTanggal = new javax.swing.JLabel();
lblJam = new javax.swing.JLabel();
garis = new javax.swing.JSeparator();
btnPesan = new javax.swing.JButton();
btnPelanggan = new javax.swing.JButton();
btnPaket = new javax.swing.JButton();
btnRiwayat = new javax.swing.JButton();

lblJudul = new javax.swing.JLabel();
lblNamaPelanggan = new javax.swing.JLabel();
txtNamaPelanggan = new javax.swing.JTextField();
btnPelangganBaru = new javax.swing.JButton();
...
```

This is the critical order: **containers → controls → layouts**.

### 16.4 Add the section panels to `content`

`content` should normally use a vertical GroupLayout:

```text
margin
  lblJudul
  gap
  panelPelanggan
  gap
  panelKendaraan
  gap
  panelPaket
  gap
  panelPesanan (fills)
margin
```

Use `TitledBorder` on each section panel if a title is required.

### 16.5 Layout each section independently

Inside `panelPelanggan`:

```text
label Nama Pelanggan
text field
button Pelanggan Baru
```

Inside `panelKendaraan`:

```text
label Nomor Polisi
text field
combo Kategori
```

Inside `panelPaket`:

```text
search label
search field
scroll pane + table
```

Inside `panelPesanan`:

```text
scroll pane + table
summary labels
pay button
```

Build each panel’s GroupLayout before building `content`’s GroupLayout.

### 16.6 Mirror into `transaksi.form`

For every `JPanel` created above, add a `<Container class="javax.swing.JPanel" name="...">`
node under its parent’s `<SubComponents>`.

For every control, add a `<Component class="javax.swing.JXxx" name="...">` node.

For each container, add both:

```xml
<Layout>
  <DimensionLayout dim="0">...</DimensionLayout>
  <DimensionLayout dim="1">...</DimensionLayout>
</Layout>
```

### 16.7 Avoid custom section classes

The existing project contains custom classes such as `RoundedPanel` and `SectionPanel`.
For this plain-view requirement, do not use them in the new view.

Instead of:

```java
panelPelanggan = new view.SectionPanel();
```

use:

```java
panelPelanggan = new javax.swing.JPanel();
panelPelanggan.setBorder(javax.swing.BorderFactory.createTitledBorder("Pelanggan"));
```

This keeps the form editable with the standard NetBeans palette and avoids custom beans
in the `.form`.

### 16.8 Special note for `JTable` inside these sections

For both `tabelLayanan` and `tabelPesanan`:

- create `JScrollPane` first,
- create `JTable`,
- set the table model,
- call `scroll.setViewportView(table)`,
- add the scroll pane to the section panel,
- add the scroll pane to that panel’s GroupLayout.

Do not add the table directly to the panel.

---

## 17. Validation Procedure

### 17.1 XML well-formed check

PowerShell:

```powershell
try {
    [xml]$x = Get-Content -Raw 'src\view\transaksi.form'
    'XML OK'
} catch {
    $_.Exception.Message
}
```

### 17.2 Component reference check

```powershell
$xml = [xml](Get-Content -Raw 'src\view\transaksi.form')
$all = New-Object System.Collections.Generic.HashSet[string]
$xml.SelectNodes('//Component[@name] | //Container[@name]') | ForEach-Object {
    [void]$all.Add($_.name)
}
$refs = New-Object System.Collections.Generic.HashSet[string]
$xml.SelectNodes('//Layout//Component[@id] | //Layout//Container[@id]') | ForEach-Object {
    [void]$refs.Add($_.id)
}

"Missing from layout:"
$all | Where-Object { -not $refs.Contains($_) }
"Dangling refs:"
$refs | Where-Object { -not $all.Contains($_) }
```

Expected exception: a `JTable` inside a `JScrollPane` does not appear in a GroupLayout,
because it belongs to `JScrollPaneSupportLayout`.

Any other missing/dangling ID is an error.

### 17.3 Compile

```powershell
$files = Get-ChildItem -Path 'src' -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force -Path 'build\manual-classes' | Out-Null
javac -encoding UTF-8 -d 'build\manual-classes' -cp 'lib\mysql-connector-j-9.7.0.jar' $files
```

Or use NetBeans **Clean and Build**.

### 17.4 Verify Design view

1. Open the project in NetBeans.
2. Open `src/view/ViewName.java`.
3. Click **Design**.
4. Confirm all panels and controls appear.
5. Open **Navigator** and confirm the hierarchy.
6. If the canvas is blank, fix the `.form` before doing anything else.

### 17.5 Optional command-line NetBeans verification

```powershell
$userDir = "$env:TEMP\nb-verify-user"
$cacheDir = "$env:TEMP\nb-verify-cache"
New-Item -ItemType Directory -Force -Path $userDir, $cacheDir | Out-Null

Start-Process -FilePath 'D:\Apache NetBeans\bin\netbeans.exe' -ArgumentList @(
    '--userdir', $userDir,
    '--cachedir', $cacheDir,
    '--nosplash',
    '--open', (Resolve-Path 'src\view\transaksi.java').Path
)
```

Wait for NetBeans, then click **Design**.

### 17.6 Runtime smoke test

```powershell
java -cp "build\manual-classes;lib\mysql-connector-j-9.7.0.jar" view.transaksi
```

Check that:

- the frame opens,
- all panels appear,
- tables are visible,
- buttons do not throw exceptions,
- resizing does not break the layout.

---

## 18. Troubleshooting for Any View

### 18.1 Design tab is blank

Check:

1. Is the `.form` file present?
2. Is the base name exactly the same?
3. Is the `.form` still the empty placeholder?
4. Is the XML well-formed?
5. Does the root layout reference the root panel?
6. Does the root panel exist under `<SubComponents>`?
7. Are all IDs valid?

### 18.2 Design shows an error dialog

Common causes:

- unsupported border info class,
- malformed table model XML,
- missing `JScrollPaneSupportLayout`,
- missing `SubComponents`,
- layout component ID not declared,
- incompatible group nesting.

Fix one error at a time and reopen the form.

### 18.3 GroupLayout exception at runtime

Typical message:

```text
component ... is not attached to a horizontal group
```

or:

```text
component ... is not attached to a vertical group
```

Add the missing component to the correct group.

### 18.4 Component does not appear or has zero size

Check:

- component is in the correct parent’s `<SubComponents>`,
- component is in both layout dimensions,
- `max` is not `0`,
- `pref` is not `0` unless intentional,
- parent container has a non-zero preferred size,
- scroll pane uses support layout.

### 18.5 Table is missing

Check:

- `JTable` is inside `JScrollPane`,
- `scrollPane.setViewportView(table)` exists,
- scroll pane is inside a `JPanel`,
- scroll pane is in the parent GroupLayout,
- table model has at least one column.

### 18.6 Table appears empty in Design view

Add `<Data value="..."/>` rows under each `<Column>` in `.form`.

### 18.7 Source logic disappears after editing Design

Move logic outside the generated guards.

Safe:

```java
//GEN-END:initComponents

private void siapkanTampilan() { ... }
```

Unsafe:

```java
// inside initComponents(), before GEN-END
btnTambah.addActionListener(...);
```

### 18.8 A new `JPanel` was created but Design view ignores it

Add it to:

- parent `<SubComponents>`,
- parent horizontal layout,
- parent vertical layout,

and in Java:

- instantiate it,
- add it to parent,
- add it to parent layout,
- declare its field.

### 18.9 Form names and Java fields do not match

Update all occurrences:

- `.form` `name`,
- `.form` layout `id`,
- Java field,
- Java instantiation,
- Java property calls,
- Java layout references.

### 18.10 Form opens at the wrong size

Check the root layout preferred size:

```xml
<Component id="panelUtama" min="-2" pref="1000" max="32767" .../>
```

and:

```xml
<Component id="panelUtama" min="-2" pref="690" max="32767" .../>
```

Do not also set conflicting `setSize(...)` calls in unrelated places.

---

## 19. Reusable `.form` Template

Replace all placeholders.

```xml
<?xml version="1.0" encoding="UTF-8" ?>

<Form version="1.3" maxVersion="1.9" type="org.netbeans.modules.form.forminfo.JFrameFormInfo">
  <Properties>
    <Property name="defaultCloseOperation" type="int" value="3"/>
    <Property name="title" type="java.lang.String" value="VIEW_TITLE"/>
    <Property name="resizable" type="boolean" value="false"/>
  </Properties>
  <SyntheticProperties>
    <SyntheticProperty name="formSizePolicy" type="int" value="1"/>
    <SyntheticProperty name="generateCenter" type="boolean" value="false"/>
  </SyntheticProperties>
  <AuxValues>
    <AuxValue name="FormSettings_autoResourcing" type="java.lang.Integer" value="0"/>
    <AuxValue name="FormSettings_autoSetComponentName" type="java.lang.Boolean" value="false"/>
    <AuxValue name="FormSettings_generateFQN" type="java.lang.Boolean" value="true"/>
    <AuxValue name="FormSettings_generateMnemonicsCode" type="java.lang.Boolean" value="false"/>
    <AuxValue name="FormSettings_i18nAutoMode" type="java.lang.Boolean" value="false"/>
    <AuxValue name="FormSettings_layoutCodeTarget" type="java.lang.Integer" value="1"/>
    <AuxValue name="FormSettings_listenerGenerationStyle" type="java.lang.Integer" value="3"/>
    <AuxValue name="FormSettings_variablesLocal" type="java.lang.Boolean" value="false"/>
    <AuxValue name="FormSettings_variablesModifier" type="java.lang.Integer" value="2"/>
  </AuxValues>

  <Layout>
    <DimensionLayout dim="0">
      <Group type="103" groupAlignment="0" attributes="0">
          <Component id="panelUtama" min="-2" pref="1000" max="32767" attributes="0"/>
      </Group>
    </DimensionLayout>
    <DimensionLayout dim="1">
      <Group type="103" groupAlignment="0" attributes="0">
          <Component id="panelUtama" min="-2" pref="690" max="32767" attributes="0"/>
      </Group>
    </DimensionLayout>
  </Layout>

  <SubComponents>
    <Container class="javax.swing.JPanel" name="panelUtama">
      <Layout>
        <DimensionLayout dim="0">
          <Group type="103" groupAlignment="0" attributes="0">
              <Group type="102" alignment="0" attributes="0">
                  <EmptySpace max="-2" attributes="0"/>
                  <Component id="sidebar" min="-2" pref="200" max="-2" attributes="0"/>
                  <EmptySpace max="-2" attributes="0"/>
                  <Component id="content" min="-2" max="32767" attributes="0"/>
                  <EmptySpace max="-2" attributes="0"/>
              </Group>
          </Group>
        </DimensionLayout>
        <DimensionLayout dim="1">
          <Group type="103" groupAlignment="0" attributes="0">
              <Group type="102" alignment="0" attributes="0">
                  <EmptySpace max="-2" attributes="0"/>
                  <Group type="103" groupAlignment="0" attributes="0">
                      <Component id="sidebar" max="32767" attributes="0"/>
                      <Component id="content" max="32767" attributes="0"/>
                  </Group>
                  <EmptySpace max="-2" attributes="0"/>
              </Group>
          </Group>
        </DimensionLayout>
      </Layout>
      <SubComponents>
        <Container class="javax.swing.JPanel" name="sidebar">
          <!-- sidebar layout and children -->
        </Container>
        <Container class="javax.swing.JPanel" name="content">
          <!-- content layout and children -->
        </Container>
      </SubComponents>
    </Container>
  </SubComponents>
</Form>
```

---

## 20. Reusable Java Skeleton

```java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

/**
 *
 * @author ...
 */
public class ViewName extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(ViewName.class.getName());

    public ViewName() {
        initComponents();
        siapkanTampilan();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelUtama = new javax.swing.JPanel();
        sidebar = new javax.swing.JPanel();
        content = new javax.swing.JPanel();

        // create section panels before their controls
        panelSectionSatu = new javax.swing.JPanel();
        panelSectionDua = new javax.swing.JPanel();

        // controls
        lblJudul = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        scrollData = new javax.swing.JScrollPane();
        tabelData = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("VIEW_TITLE");

        // properties

        // layouts

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, 690, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void siapkanTampilan() {
        // custom logic
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new ViewName().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelUtama;
    private javax.swing.JPanel sidebar;
    private javax.swing.JPanel content;
    private javax.swing.JPanel panelSectionSatu;
    private javax.swing.JPanel panelSectionDua;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JTextField txtNama;
    private javax.swing.JButton btnTambah;
    private javax.swing.JScrollPane scrollData;
    private javax.swing.JTable tabelData;
    // End of variables declaration//GEN-END:variables
}
```

---

## 21. Agent Checklist

Before completing any view:

- [ ] The target class and form are in `src/view`.
- [ ] The `.java` and `.form` base names are identical.
- [ ] The root `JPanel` was created before its children.
- [ ] All section `JPanel`s were created before their controls.
- [ ] Every component has a meaningful variable name.
- [ ] No custom component class is used.
- [ ] No custom color/painting is used.
- [ ] `JTable` is inside `JScrollPane`.
- [ ] Every GroupLayout child is in both dimensions.
- [ ] `.form` contains the real component hierarchy.
- [ ] `.form` contains table data for Design preview.
- [ ] Generated Java and `.form` names match.
- [ ] Custom logic is outside generated guards.
- [ ] XML is well-formed.
- [ ] Java compiles.
- [ ] NetBeans Design tab shows the view.
- [ ] Runtime smoke test passes.

If any box is unchecked, the view is not finished.

---

## 22. Quick Summary

For any new view:

```text
1. Create ViewName.java + ViewName.form.
2. Create root JPanel.
3. Create sidebar/content JPanels.
4. Create section JPanels.
5. Create controls and add them to their panels.
6. Set titles, borders, table models, and properties.
7. Build GroupLayout from inner panels to outer panels.
8. Mirror the hierarchy and layout into ViewName.form.
9. Keep generated Java and .form names identical.
10. Put custom logic outside generated guards.
11. Validate XML, compile, and open Design tab.
```

The most common mistake is adding controls before creating the `JPanel` that owns them.
Create the panels first. Then the controls. Then the layout. Then the `.form`.
