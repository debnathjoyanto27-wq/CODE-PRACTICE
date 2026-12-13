package gui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.print.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionFrame extends JFrame {

    static final Color TEAL = new Color(0x14, 0x84, 0x8E);
    static final Color PURPLE = new Color(0x7B, 0x4F, 0xB5);
    static final Color BLUE = new Color(0x1F, 0x78, 0xC1);
    static final Color GREEN = new Color(0x2E, 0x9E, 0x5B);
    static final Color RED = new Color(0xD6, 0x45, 0x45);
    static final Color AMBER = new Color(0xE8, 0xA3, 0x17);
    static final Color BG = new Color(0xEE, 0xF3, 0xF7);
    static final Color LINE = new Color(0xD0, 0xD9, 0xE2);

    static final String[] MONTHS = {"Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

    // ---------- Doctor info ----------
    JTextField doctorName = new JTextField("Dr. A. K. M. Rahman");
    JTextField specialty = new JTextField("Medicine Specialist & Diabetologist");
    JTextField hospitalName = new JTextField("City Hospital, Dhaka");
    JTextField hospitalAddress = new JTextField("123, Road 5, Dhanmondi, Dhaka");
    JTextField degreeField = new JTextField();
    List<String> degrees = new ArrayList<>(List.of("MBBS", "FCPS (Medicine)"));
    JPanel degreeListPanel = new JPanel();

    // ---------- Patient info ----------
    JTextField patientName = new JTextField("Namaro Rajo");
    JTextField patientAge = new JTextField("24");
    JComboBox<String> gender = new JComboBox<>(new String[]{"Female", "Male", "Other"});

    // ---------- Date ----------
    JComboBox<Integer> dayBox = new JComboBox<>();
    JComboBox<String> monthBox = new JComboBox<>(MONTHS);
    JComboBox<Integer> yearBox = new JComboBox<>();

    // ---------- Clinical selection ----------
    JComboBox<String> historyBox = new JComboBox<>(new String[]{
            "Fever for 2 days", "Fever since childhood", "Fever for 1 month",
            "Cough for 1 week", "Headache for 3 days", "Toothache since childhood",
            "Chest pain", "Abdominal pain", "Weakness and fatigue", "Loss of appetite"});
    JComboBox<String> testBox = new JComboBox<>(new String[]{
            "CBC (Fasting)", "CBC (2hABF)", "Lipid Profile (Random)",
            "Blood Sugar (Fasting)", "Blood Sugar (2hABF)", "HbA1c",
            "Serum Creatinine", "ECG", "Urine R/E", "Chest X-ray (PA view)",
            "Thyroid Profile (TSH)"});
    JComboBox<String> medBox = new JComboBox<>(new String[]{
            "Napa 50mg", "Napa 100mg", "Napa 250mg", "Napa 500mg", "Napa 665mg",
            "Napa Extend 665mg", "Seclo 20mg", "Seclo 40mg", "Maxpro 20mg",
            "Sergel 20mg", "Monas 10mg", "Fexo 120mg", "Metformin 500mg",
            "Zimax 500mg"});
    JComboBox<String> mealBox = new JComboBox<>(new String[]{
            "After meal", "Before meal", "With meal", "Empty stomach", "Any time"});
    JSpinner doseM = new JSpinner(new SpinnerNumberModel(1, 0, 9, 1));
    JSpinner doseN = new JSpinner(new SpinnerNumberModel(0, 0, 9, 1));
    JSpinner doseT = new JSpinner(new SpinnerNumberModel(1, 0, 9, 1));

    List<String> history = new ArrayList<>();
    List<String> tests = new ArrayList<>();
    List<String[]> meds = new ArrayList<>(); // {name, dose, meal}

    // ---------- Preview ----------
    JPanel paper = new JPanel();
    boolean showRemove = true;

    public PrescriptionFrame() {
        super("Digital Prescription System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1320, 840);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        historyBox.setEditable(true);
        testBox.setEditable(true);
        medBox.setEditable(true);

        int thisYear = LocalDate.now().getYear();
        for (int d = 1; d <= 31; d++) dayBox.addItem(d);
        for (int y = thisYear; y <= thisYear + 50; y++) yearBox.addItem(y);
        LocalDate today = LocalDate.now();
        dayBox.setSelectedItem(today.getDayOfMonth());
        monthBox.setSelectedIndex(today.getMonthValue() - 1);
        yearBox.setSelectedItem(today.getYear());

        add(buildHeader(), BorderLayout.NORTH);
        add(buildLeft(), BorderLayout.WEST);
        add(buildRight(), BorderLayout.CENTER);

        DocumentListener live = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { refresh(); }
            public void removeUpdate(DocumentEvent e) { refresh(); }
            public void changedUpdate(DocumentEvent e) { refresh(); }
        };
        for (JTextField f : new JTextField[]{doctorName, specialty, hospitalName,
                hospitalAddress, patientName, patientAge})
            f.getDocument().addDocumentListener(live);
        gender.addActionListener(e -> refresh());
        dayBox.addActionListener(e -> refresh());
        monthBox.addActionListener(e -> refresh());
        yearBox.addActionListener(e -> refresh());

        rebuildDegrees();
        refresh();
    }

    // =====================================================================
    // UI building
    // =====================================================================
    JComponent buildHeader() {
        JPanel h = new JPanel(new GridLayout(2, 1));
        h.setBackground(TEAL);
        h.setBorder(new EmptyBorder(12, 24, 12, 24));
        JLabel t = new JLabel("Digital Prescription System");
        t.setFont(new Font("SansSerif", Font.BOLD, 26));
        t.setForeground(Color.WHITE);
        JLabel s = new JLabel("Professional prescription generator");
        s.setFont(new Font("SansSerif", Font.PLAIN, 14));
        s.setForeground(new Color(0xCD, 0xEF, 0xF1));
        h.add(t);
        h.add(s);
        return h;
    }

    JComponent buildLeft() {
        ScrollPanel form = new ScrollPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(BG);
        form.setBorder(new EmptyBorder(10, 10, 10, 6));

        // ----- Doctor info -----
        JPanel doc = card("Doctor Info");
        addField(doc, "Doctor name", doctorName);
        addField(doc, "Specialty", specialty);
        addField(doc, "Hospital name", hospitalName);
        addField(doc, "Hospital address", hospitalAddress);

        JLabel dl = label("Degrees (type one, then press +)");
        doc.add(dl);
        JPanel degRow = new JPanel(new BorderLayout(6, 0));
        degRow.setOpaque(false);
        degRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        degRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        degRow.add(degreeField, BorderLayout.CENTER);
        JButton plus = colorButton("+", GREEN);
        plus.setPreferredSize(new Dimension(44, 30));
        plus.addActionListener(e -> addDegree());
        degreeField.addActionListener(e -> addDegree());
        degRow.add(plus, BorderLayout.EAST);
        doc.add(degRow);
        doc.add(Box.createVerticalStrut(4));
        degreeListPanel.setLayout(new BoxLayout(degreeListPanel, BoxLayout.Y_AXIS));
        degreeListPanel.setOpaque(false);
        degreeListPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        doc.add(degreeListPanel);
        form.add(doc);
        form.add(Box.createVerticalStrut(10));

        // ----- Patient info -----
        JPanel pat = card("Patient Info");
        addField(pat, "Patient name", patientName);
        addField(pat, "Age", patientAge);
        addField(pat, "Gender", gender);
        JLabel dateLabel = label("Date");
        pat.add(dateLabel);
        JPanel dateRow = new JPanel(new GridLayout(1, 3, 6, 0));
        dateRow.setOpaque(false);
        dateRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        dateRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        dateRow.add(dayBox);
        dateRow.add(monthBox);
        dateRow.add(yearBox);
        pat.add(dateRow);
        form.add(pat);
        form.add(Box.createVerticalStrut(10));

        // ----- Clinical selection -----
        JPanel cli = card("Clinical Selection");
        addField(cli, "History", historyBox);
        addField(cli, "Test", testBox);
        addField(cli, "Medicine", medBox);
        addField(cli, "Meal", mealBox);

        cli.add(label("Dose  (Morning - Noon - Night)"));
        JPanel dose = new JPanel(new GridLayout(1, 3, 6, 0));
        dose.setOpaque(false);
        dose.setAlignmentX(Component.LEFT_ALIGNMENT);
        dose.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        dose.add(doseM);
        dose.add(doseN);
        dose.add(doseT);
        cli.add(dose);
        cli.add(Box.createVerticalStrut(12));

        JPanel btns = new JPanel(new GridLayout(1, 3, 6, 0));
        btns.setOpaque(false);
        btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        btns.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        JButton bh = colorButton("+ History", PURPLE);
        JButton bt = colorButton("+ Test", BLUE);
        JButton bm = colorButton("+ Medicine", GREEN);
        bh.addActionListener(e -> addHistory());
        bt.addActionListener(e -> addTest());
        bm.addActionListener(e -> addMedicine());
        btns.add(bh);
        btns.add(bt);
        btns.add(bm);
        cli.add(btns);
        form.add(cli);

        JScrollPane sp = new JScrollPane(form,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        sp.setBorder(null);
        sp.getVerticalScrollBar().setUnitIncrement(16);
        sp.setPreferredSize(new Dimension(420, 100));
        return sp;
    }

    JComponent buildRight() {
        ScrollPanel canvas = new ScrollPanel();
        canvas.setLayout(new BorderLayout());
        canvas.setBackground(BG);
        canvas.setBorder(new EmptyBorder(10, 6, 10, 10));

        paper.setLayout(new BoxLayout(paper, BoxLayout.Y_AXIS));
        paper.setBackground(Color.WHITE);
        paper.setBorder(new CompoundBorder(new LineBorder(LINE),
                new EmptyBorder(24, 30, 18, 30)));
        canvas.add(paper, BorderLayout.CENTER);

        JScrollPane sp = new JScrollPane(canvas,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        sp.setBorder(null);
        sp.getVerticalScrollBar().setUnitIncrement(16);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        bottom.setBackground(BG);
        JButton upd = colorButton("Update patient info", AMBER);
        upd.setForeground(new Color(0x3D, 0x2A, 0x00));
        upd.addActionListener(e -> refresh());
        JButton print = colorButton("Print", RED);
        print.addActionListener(e -> doPrint());
        bottom.add(upd);
        bottom.add(print);

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.add(sp, BorderLayout.CENTER);
        wrap.add(bottom, BorderLayout.SOUTH);
        return wrap;
    }

    // =====================================================================
    // Actions
    // =====================================================================
    void addDegree() {
        String d = degreeField.getText().trim();
        if (d.isEmpty()) return;
        degrees.add(d);
        degreeField.setText("");
        rebuildDegrees();
        refresh();
    }

    void rebuildDegrees() {
        degreeListPanel.removeAll();
        for (int i = 0; i < degrees.size(); i++) {
            final int idx = i;
            JPanel row = new JPanel(new BorderLayout(6, 0));
            row.setBackground(new Color(0xE4, 0xF3, 0xF4));
            row.setBorder(new EmptyBorder(3, 8, 3, 4));
            row.setAlignmentX(Component.LEFT_ALIGNMENT);
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
            JLabel l = new JLabel(degrees.get(i));
            l.setForeground(new Color(0x0A, 0x5F, 0x67));
            JButton x = smallX();
            x.addActionListener(e -> {
                degrees.remove(idx);
                rebuildDegrees();
                refresh();
            });
            row.add(l, BorderLayout.CENTER);
            row.add(x, BorderLayout.EAST);
            degreeListPanel.add(row);
            degreeListPanel.add(Box.createVerticalStrut(3));
        }
        degreeListPanel.revalidate();
        degreeListPanel.repaint();
    }

    void addHistory() {
        String s = text(historyBox);
        if (s.isEmpty()) return;
        history.add(s);
        rememberItem(historyBox, s);
        refresh();
    }

    void addTest() {
        String s = text(testBox);
        if (s.isEmpty()) return;
        tests.add(s);
        rememberItem(testBox, s);
        refresh();
    }

    void addMedicine() {
        String s = text(medBox);
        if (s.isEmpty()) return;
        String dose = doseM.getValue() + "-" + doseN.getValue() + "-" + doseT.getValue();
        meds.add(new String[]{s, dose, String.valueOf(mealBox.getSelectedItem())});
        rememberItem(medBox, s);
        refresh();
    }

    static String text(JComboBox<String> box) {
        Object o = box.getEditor().getItem();
        return o == null ? "" : o.toString().trim();
    }

    static void rememberItem(JComboBox<String> box, String s) {
        for (int i = 0; i < box.getItemCount(); i++)
            if (box.getItemAt(i).equalsIgnoreCase(s)) return;
        box.addItem(s);
    }

    void doPrint() {
        showRemove = false;
        refresh();
        paper.validate();
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setJobName("Prescription");
        job.setPrintable((g, pf, idx) -> {
            if (idx > 0) return Printable.NO_SUCH_PAGE;
            Graphics2D g2 = (Graphics2D) g;
            g2.translate(pf.getImageableX(), pf.getImageableY());
            double sx = pf.getImageableWidth() / paper.getWidth();
            double sy = pf.getImageableHeight() / paper.getHeight();
            double s = Math.min(sx, sy);
            g2.scale(s, s);
            paper.printAll(g2);
            return Printable.PAGE_EXISTS;
        });
        try {
            if (job.printDialog()) job.print();
        } catch (PrinterException ex) {
            JOptionPane.showMessageDialog(this, "Print failed: " + ex.getMessage());
        } finally {
            showRemove = true;
            refresh();
        }
    }

    // =====================================================================
    // Prescription preview
    // =====================================================================
    String dateText() {
        return String.format("%02d %s %d", (Integer) dayBox.getSelectedItem(),
                monthBox.getSelectedItem(), (Integer) yearBox.getSelectedItem());
    }

    void refresh() {
        paper.removeAll();

        paper.add(centered(new Logo()));
        paper.add(Box.createVerticalStrut(6));
        paper.add(centeredLabel(hospitalName.getText(),
                new Font("Serif", Font.BOLD, 28), TEAL));
        paper.add(centeredLabel(doctorName.getText(),
                new Font("Serif", Font.BOLD, 22), new Color(0x22, 0x22, 0x22)));

        String deg = String.join(", ", degrees);
        JLabel degLabel = new JLabel("<html><div style='text-align:center;width:460px'>"
                + escape(deg) + "</div></html>", SwingConstants.CENTER);
        degLabel.setFont(new Font("Serif", Font.PLAIN, 15));
        degLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        degLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, degLabel.getPreferredSize().height));
        paper.add(degLabel);

        paper.add(centeredLabel(specialty.getText(),
                new Font("Serif", Font.ITALIC, 15), new Color(0x44, 0x44, 0x44)));
        paper.add(centeredLabel(hospitalAddress.getText(),
                new Font("Serif", Font.PLAIN, 13), new Color(0x66, 0x66, 0x66)));
        paper.add(Box.createVerticalStrut(12));

        // patient row
        JPanel prow = new JPanel(new GridLayout(1, 4, 8, 0));
        prow.setOpaque(false);
        prow.setBorder(new CompoundBorder(new MatteBorder(2, 0, 2, 0, TEAL),
                new EmptyBorder(8, 2, 8, 2)));
        prow.setAlignmentX(Component.CENTER_ALIGNMENT);
        prow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        prow.add(boldLabel("Name: " + patientName.getText()));
        prow.add(boldLabel("Age: " + patientAge.getText()));
        prow.add(boldLabel("Gender: " + gender.getSelectedItem()));
        prow.add(boldLabel("Date: " + dateText()));
        paper.add(prow);
        paper.add(Box.createVerticalStrut(10));

        // three columns
        JPanel cols = new JPanel(new GridLayout(1, 3));
        cols.setOpaque(false);
        cols.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel hItems = itemsPanel();
        for (int i = 0; i < history.size(); i++) {
            final int idx = i;
            hItems.add(itemRow("&bull; " + escape(history.get(i)), PURPLE,
                    () -> { history.remove(idx); refresh(); }));
        }
        JPanel tItems = itemsPanel();
        for (int i = 0; i < tests.size(); i++) {
            final int idx = i;
            tItems.add(itemRow("&bull; " + escape(tests.get(i)), BLUE,
                    () -> { tests.remove(idx); refresh(); }));
        }
        JPanel mItems = itemsPanel();
        for (int i = 0; i < meds.size(); i++) {
            final int idx = i;
            String[] m = meds.get(i);
            String html = "&bull; " + escape(m[0]) + " &nbsp;[" + m[1] + "]"
                    + "<br><span style='font-size:10px;color:#555555'>&nbsp;&nbsp;"
                    + escape(m[2]) + "</span>";
            mItems.add(itemRow(html, GREEN, () -> { meds.remove(idx); refresh(); }));
        }
        cols.add(column("History", PURPLE, hItems, true));
        cols.add(column("Tests", BLUE, tItems, true));
        cols.add(column("Rx (Medicines)", GREEN, mItems, false));
        paper.add(cols);

        // signature
        paper.add(Box.createVerticalStrut(14));
        JPanel sig = new JPanel();
        sig.setLayout(new BoxLayout(sig, BoxLayout.Y_AXIS));
        sig.setOpaque(false);
        sig.setBorder(new MatteBorder(1, 0, 0, 0, Color.DARK_GRAY));
        JLabel s1 = new JLabel("Signature");
        s1.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel s2 = new JLabel(doctorName.getText());
        s2.setFont(new Font("SansSerif", Font.BOLD, 12));
        s1.setAlignmentX(Component.LEFT_ALIGNMENT);
        s2.setAlignmentX(Component.LEFT_ALIGNMENT);
        sig.add(s1);
        sig.add(s2);
        JPanel sigWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        sigWrap.setOpaque(false);
        sigWrap.setAlignmentX(Component.CENTER_ALIGNMENT);
        sigWrap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        sigWrap.add(sig);
        paper.add(sigWrap);

        paper.revalidate();
        paper.repaint();
    }

    JPanel itemsPanel() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        return p;
    }

    JPanel column(String title, Color c, JPanel items, boolean rightLine) {
        JPanel col = new JPanel(new BorderLayout()) {
            @Override
            public Dimension getPreferredSize() {
                Dimension d = super.getPreferredSize();
                d.height = Math.max(d.height, 340);
                return d;
            }
        };
        col.setOpaque(false);
        Border pad = new EmptyBorder(6, 10, 6, 10);
        col.setBorder(rightLine
                ? new CompoundBorder(new MatteBorder(0, 0, 0, 1, LINE), pad) : pad);
        JLabel t = new JLabel(title, SwingConstants.CENTER);
        t.setFont(new Font("Serif", Font.BOLD, 20));
        t.setForeground(c);
        t.setBorder(new EmptyBorder(0, 0, 8, 0));
        col.add(t, BorderLayout.NORTH);
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.add(items, BorderLayout.NORTH);
        col.add(wrap, BorderLayout.CENTER);
        return col;
    }

    JPanel itemRow(String html, Color c, Runnable onRemove) {
        JPanel r = new JPanel(new BorderLayout(4, 0));
        r.setOpaque(false);
        r.setBorder(new EmptyBorder(3, 0, 3, 0));
        r.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel l = new JLabel("<html>" + html + "</html>");
        l.setFont(new Font("SansSerif", Font.PLAIN, 14));
        l.setForeground(c);
        r.add(l, BorderLayout.CENTER);
        if (showRemove) {
            JButton x = smallX();
            x.addActionListener(e -> onRemove.run());
            r.add(x, BorderLayout.EAST);
        }
        return r;
    }

    // =====================================================================
    // Small helpers
    // =====================================================================
    static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    JPanel centered(JComponent c) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        p.setOpaque(false);
        p.setAlignmentX(Component.CENTER_ALIGNMENT);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, c.getPreferredSize().height));
        p.add(c);
        return p;
    }

    JLabel centeredLabel(String text, Font f, Color c) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(f);
        l.setForeground(c);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        l.setMaximumSize(new Dimension(Integer.MAX_VALUE, l.getPreferredSize().height + 4));
        return l;
    }

    JLabel boldLabel(String s) {
        JLabel l = new JLabel(s);
        l.setFont(new Font("SansSerif", Font.BOLD, 14));
        return l;
    }

    JPanel card(String title) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(new CompoundBorder(new LineBorder(LINE, 1, true),
                new EmptyBorder(10, 12, 12, 12)));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel t = new JLabel(title);
        t.setFont(new Font("SansSerif", Font.BOLD, 16));
        t.setForeground(TEAL);
        t.setBorder(new EmptyBorder(0, 0, 6, 0));
        t.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(t);
        return p;
    }

    JLabel label(String s) {
        JLabel l = new JLabel(s);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setForeground(new Color(0x55, 0x65, 0x75));
        l.setBorder(new EmptyBorder(6, 0, 3, 0));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    void addField(JPanel p, String name, JComponent c) {
        p.add(label(name));
        c.setAlignmentX(Component.LEFT_ALIGNMENT);
        c.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        c.setPreferredSize(new Dimension(100, 32));
        p.add(c);
    }

    JButton colorButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setContentAreaFilled(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(150, 34));
        return b;
    }

    JButton smallX() {
        JButton x = new JButton("\u00D7");
        x.setForeground(RED);
        x.setFont(new Font("SansSerif", Font.BOLD, 14));
        x.setMargin(new Insets(0, 4, 0, 4));
        x.setBorderPainted(false);
        x.setContentAreaFilled(false);
        x.setFocusPainted(false);
        x.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        x.setPreferredSize(new Dimension(24, 22));
        return x;
    }

    // Red plus logo
    static class Logo extends JComponent {
        Logo() { setPreferredSize(new Dimension(54, 54)); }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(RED);
            int w = getWidth(), h = getHeight(), t = (int) (w * 0.34);
            g2.fillRoundRect((w - t) / 2, 2, t, h - 4, 8, 8);
            g2.fillRoundRect(2, (h - t) / 2, w - 4, t, 8, 8);
            g2.dispose();
        }
    }

    // Panel that scrolls vertically only (width follows the window)
    static class ScrollPanel extends JPanel implements Scrollable {
        public Dimension getPreferredScrollableViewportSize() { return getPreferredSize(); }
        public int getScrollableUnitIncrement(Rectangle r, int o, int d) { return 16; }
        public int getScrollableBlockIncrement(Rectangle r, int o, int d) { return 120; }
        public boolean getScrollableTracksViewportWidth() { return true; }
        public boolean getScrollableTracksViewportHeight() { return false; }
    }
}