<Global.Microsoft.VisualBasic.CompilerServices.DesignerGenerated()> _
Partial Class Form2
    Inherits System.Windows.Forms.Form

    'Form overrides dispose to clean up the component list.
    <System.Diagnostics.DebuggerNonUserCode()> _
    Protected Overrides Sub Dispose(ByVal disposing As Boolean)
        Try
            If disposing AndAlso components IsNot Nothing Then
                components.Dispose()
            End If
        Finally
            MyBase.Dispose(disposing)
        End Try
    End Sub

    'Required by the Windows Form Designer
    Private components As System.ComponentModel.IContainer

    'NOTE: The following procedure is required by the Windows Form Designer
    'It can be modified using the Windows Form Designer.  
    'Do not modify it using the code editor.
    <System.Diagnostics.DebuggerStepThrough()> _
    Private Sub InitializeComponent()
        Me.txtA = New System.Windows.Forms.TextBox()
        Me.txtB = New System.Windows.Forms.TextBox()
        Me.radCong = New System.Windows.Forms.RadioButton()
        Me.radTru = New System.Windows.Forms.RadioButton()
        Me.radNhan = New System.Windows.Forms.RadioButton()
        Me.radChia = New System.Windows.Forms.RadioButton()
        Me.radChiaDu = New System.Windows.Forms.RadioButton()
        Me.radLuyThua = New System.Windows.Forms.RadioButton()
        Me.radChiaNguyen = New System.Windows.Forms.RadioButton()
        Me.Label1 = New System.Windows.Forms.Label()
        Me.txtKQ = New System.Windows.Forms.TextBox()
        Me.btnTinh = New System.Windows.Forms.Button()
        Me.Label2 = New System.Windows.Forms.Label()
        Me.Label3 = New System.Windows.Forms.Label()
        Me.GroupBox1 = New System.Windows.Forms.GroupBox()
        Me.GroupBox1.SuspendLayout()
        Me.SuspendLayout()
        '
        'txtA
        '
        Me.txtA.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.txtA.Location = New System.Drawing.Point(207, 295)
        Me.txtA.Name = "txtA"
        Me.txtA.Size = New System.Drawing.Size(100, 27)
        Me.txtA.TabIndex = 0
        '
        'txtB
        '
        Me.txtB.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.txtB.Location = New System.Drawing.Point(207, 368)
        Me.txtB.Name = "txtB"
        Me.txtB.Size = New System.Drawing.Size(100, 27)
        Me.txtB.TabIndex = 1
        '
        'radCong
        '
        Me.radCong.AutoSize = True
        Me.radCong.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, CType((System.Drawing.FontStyle.Bold Or System.Drawing.FontStyle.Italic), System.Drawing.FontStyle), System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.radCong.ForeColor = System.Drawing.SystemColors.InactiveCaptionText
        Me.radCong.Location = New System.Drawing.Point(45, 28)
        Me.radCong.Name = "radCong"
        Me.radCong.Size = New System.Drawing.Size(118, 24)
        Me.radCong.TabIndex = 2
        Me.radCong.TabStop = True
        Me.radCong.Text = "Phép cộng"
        Me.radCong.UseVisualStyleBackColor = True
        '
        'radTru
        '
        Me.radTru.AutoSize = True
        Me.radTru.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, CType((System.Drawing.FontStyle.Bold Or System.Drawing.FontStyle.Italic), System.Drawing.FontStyle), System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.radTru.ForeColor = System.Drawing.SystemColors.InactiveCaptionText
        Me.radTru.Location = New System.Drawing.Point(45, 66)
        Me.radTru.Name = "radTru"
        Me.radTru.Size = New System.Drawing.Size(101, 24)
        Me.radTru.TabIndex = 3
        Me.radTru.TabStop = True
        Me.radTru.Text = "Phép trừ"
        Me.radTru.UseVisualStyleBackColor = True
        '
        'radNhan
        '
        Me.radNhan.AutoSize = True
        Me.radNhan.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, CType((System.Drawing.FontStyle.Bold Or System.Drawing.FontStyle.Italic), System.Drawing.FontStyle), System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.radNhan.ForeColor = System.Drawing.SystemColors.InactiveCaptionText
        Me.radNhan.Location = New System.Drawing.Point(45, 104)
        Me.radNhan.Name = "radNhan"
        Me.radNhan.Size = New System.Drawing.Size(118, 24)
        Me.radNhan.TabIndex = 4
        Me.radNhan.TabStop = True
        Me.radNhan.Text = "Phép nhân"
        Me.radNhan.UseVisualStyleBackColor = True
        '
        'radChia
        '
        Me.radChia.AutoSize = True
        Me.radChia.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, CType((System.Drawing.FontStyle.Bold Or System.Drawing.FontStyle.Italic), System.Drawing.FontStyle), System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.radChia.ForeColor = System.Drawing.SystemColors.InactiveCaptionText
        Me.radChia.Location = New System.Drawing.Point(45, 141)
        Me.radChia.Name = "radChia"
        Me.radChia.Size = New System.Drawing.Size(113, 24)
        Me.radChia.TabIndex = 5
        Me.radChia.TabStop = True
        Me.radChia.Text = "Phép chia"
        Me.radChia.UseVisualStyleBackColor = True
        '
        'radChiaDu
        '
        Me.radChiaDu.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, CType((System.Drawing.FontStyle.Bold Or System.Drawing.FontStyle.Italic), System.Drawing.FontStyle), System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.radChiaDu.ForeColor = System.Drawing.SystemColors.InactiveCaptionText
        Me.radChiaDu.Location = New System.Drawing.Point(206, 28)
        Me.radChiaDu.Name = "radChiaDu"
        Me.radChiaDu.Size = New System.Drawing.Size(217, 30)
        Me.radChiaDu.TabIndex = 6
        Me.radChiaDu.TabStop = True
        Me.radChiaDu.Text = "phép chia lấy dư"
        Me.radChiaDu.UseVisualStyleBackColor = True
        '
        'radLuyThua
        '
        Me.radLuyThua.AutoSize = True
        Me.radLuyThua.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, CType((System.Drawing.FontStyle.Bold Or System.Drawing.FontStyle.Italic), System.Drawing.FontStyle), System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.radLuyThua.ForeColor = System.Drawing.SystemColors.InactiveCaptionText
        Me.radLuyThua.Location = New System.Drawing.Point(206, 64)
        Me.radLuyThua.Name = "radLuyThua"
        Me.radLuyThua.Size = New System.Drawing.Size(142, 24)
        Me.radLuyThua.TabIndex = 7
        Me.radLuyThua.TabStop = True
        Me.radLuyThua.Text = "phép lũy thừa"
        Me.radLuyThua.UseVisualStyleBackColor = True
        '
        'radChiaNguyen
        '
        Me.radChiaNguyen.AutoSize = True
        Me.radChiaNguyen.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, CType((System.Drawing.FontStyle.Bold Or System.Drawing.FontStyle.Italic), System.Drawing.FontStyle), System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.radChiaNguyen.ForeColor = System.Drawing.SystemColors.InactiveCaptionText
        Me.radChiaNguyen.Location = New System.Drawing.Point(206, 104)
        Me.radChiaNguyen.Name = "radChiaNguyen"
        Me.radChiaNguyen.Size = New System.Drawing.Size(163, 24)
        Me.radChiaNguyen.TabIndex = 8
        Me.radChiaNguyen.TabStop = True
        Me.radChiaNguyen.Text = "Chia lấy nguyên"
        Me.radChiaNguyen.UseVisualStyleBackColor = True
        '
        'Label1
        '
        Me.Label1.AutoSize = True
        Me.Label1.BackColor = System.Drawing.Color.Transparent
        Me.Label1.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.Label1.Location = New System.Drawing.Point(449, 276)
        Me.Label1.Name = "Label1"
        Me.Label1.Size = New System.Drawing.Size(73, 20)
        Me.Label1.TabIndex = 9
        Me.Label1.Text = "Kết quả"
        '
        'txtKQ
        '
        Me.txtKQ.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.txtKQ.Location = New System.Drawing.Point(452, 303)
        Me.txtKQ.Name = "txtKQ"
        Me.txtKQ.Size = New System.Drawing.Size(100, 27)
        Me.txtKQ.TabIndex = 10
        '
        'btnTinh
        '
        Me.btnTinh.BackColor = System.Drawing.SystemColors.Info
        Me.btnTinh.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.btnTinh.Location = New System.Drawing.Point(452, 364)
        Me.btnTinh.Name = "btnTinh"
        Me.btnTinh.Size = New System.Drawing.Size(100, 31)
        Me.btnTinh.TabIndex = 11
        Me.btnTinh.Text = "Tính"
        Me.btnTinh.UseVisualStyleBackColor = False
        '
        'Label2
        '
        Me.Label2.AutoSize = True
        Me.Label2.BackColor = System.Drawing.Color.Transparent
        Me.Label2.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.Label2.Location = New System.Drawing.Point(204, 276)
        Me.Label2.Name = "Label2"
        Me.Label2.Size = New System.Drawing.Size(78, 20)
        Me.Label2.TabIndex = 12
        Me.Label2.Text = "Giá trị 1"
        '
        'Label3
        '
        Me.Label3.AutoSize = True
        Me.Label3.BackColor = System.Drawing.Color.Transparent
        Me.Label3.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.Label3.Location = New System.Drawing.Point(204, 349)
        Me.Label3.Name = "Label3"
        Me.Label3.Size = New System.Drawing.Size(78, 20)
        Me.Label3.TabIndex = 13
        Me.Label3.Text = "Giá trị 2"
        '
        'GroupBox1
        '
        Me.GroupBox1.BackColor = System.Drawing.Color.Transparent
        Me.GroupBox1.Controls.Add(Me.radChiaNguyen)
        Me.GroupBox1.Controls.Add(Me.radCong)
        Me.GroupBox1.Controls.Add(Me.radTru)
        Me.GroupBox1.Controls.Add(Me.radNhan)
        Me.GroupBox1.Controls.Add(Me.radChia)
        Me.GroupBox1.Controls.Add(Me.radChiaDu)
        Me.GroupBox1.Controls.Add(Me.radLuyThua)
        Me.GroupBox1.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.GroupBox1.ForeColor = System.Drawing.SystemColors.HotTrack
        Me.GroupBox1.Location = New System.Drawing.Point(224, 41)
        Me.GroupBox1.Name = "GroupBox1"
        Me.GroupBox1.Size = New System.Drawing.Size(451, 211)
        Me.GroupBox1.TabIndex = 14
        Me.GroupBox1.TabStop = False
        Me.GroupBox1.Text = "Toán tử"
        '
        'Form2
        '
        Me.AutoScaleDimensions = New System.Drawing.SizeF(8.0!, 16.0!)
        Me.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font
        Me.BackgroundImage = Global.TH_LTTQ3.My.Resources.Resources.nen3
        Me.BackgroundImageLayout = System.Windows.Forms.ImageLayout.Stretch
        Me.ClientSize = New System.Drawing.Size(870, 496)
        Me.Controls.Add(Me.GroupBox1)
        Me.Controls.Add(Me.Label3)
        Me.Controls.Add(Me.Label2)
        Me.Controls.Add(Me.btnTinh)
        Me.Controls.Add(Me.txtKQ)
        Me.Controls.Add(Me.Label1)
        Me.Controls.Add(Me.txtB)
        Me.Controls.Add(Me.txtA)
        Me.Name = "Form2"
        Me.Text = "Form2"
        Me.GroupBox1.ResumeLayout(False)
        Me.GroupBox1.PerformLayout()
        Me.ResumeLayout(False)
        Me.PerformLayout()

    End Sub

    Friend WithEvents txtA As TextBox
    Friend WithEvents txtB As TextBox
    Friend WithEvents radCong As RadioButton
    Friend WithEvents radTru As RadioButton
    Friend WithEvents radNhan As RadioButton
    Friend WithEvents radChia As RadioButton
    Friend WithEvents radChiaDu As RadioButton
    Friend WithEvents radLuyThua As RadioButton
    Friend WithEvents radChiaNguyen As RadioButton
    Friend WithEvents Label1 As Label
    Friend WithEvents txtKQ As TextBox
    Friend WithEvents btnTinh As Button
    Friend WithEvents Label2 As Label
    Friend WithEvents Label3 As Label
    Friend WithEvents GroupBox1 As GroupBox
End Class
