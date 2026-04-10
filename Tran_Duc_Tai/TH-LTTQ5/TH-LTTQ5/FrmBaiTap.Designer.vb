<Global.Microsoft.VisualBasic.CompilerServices.DesignerGenerated()>
Partial Class FrmBaiTap
    Inherits System.Windows.Forms.Form

    'Form overrides dispose to clean up the component list.
    <System.Diagnostics.DebuggerNonUserCode()>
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
    <System.Diagnostics.DebuggerStepThrough()>
    Private Sub InitializeComponent()
        Me.components = New System.ComponentModel.Container()
        Me.lblDeBai = New System.Windows.Forms.TextBox()
        Me.Label2 = New System.Windows.Forms.Label()
        Me.txtN = New System.Windows.Forms.TextBox()
        Me.btnTinh = New System.Windows.Forms.Button()
        Me.Label1 = New System.Windows.Forms.Label()
        Me.lblKetQua = New System.Windows.Forms.Label()
        Me.txtDaySo = New System.Windows.Forms.TextBox()
        Me.lblTenBai = New System.Windows.Forms.Label()
        Me.Label3 = New System.Windows.Forms.Label()
        Me.ImageList1 = New System.Windows.Forms.ImageList(Me.components)
        Me.ImageList2 = New System.Windows.Forms.ImageList(Me.components)
        Me.PictureBox1 = New System.Windows.Forms.PictureBox()
        CType(Me.PictureBox1, System.ComponentModel.ISupportInitialize).BeginInit()
        Me.SuspendLayout()
        '
        'lblDeBai
        '
        Me.lblDeBai.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Regular, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.lblDeBai.Location = New System.Drawing.Point(228, 113)
        Me.lblDeBai.Name = "lblDeBai"
        Me.lblDeBai.Size = New System.Drawing.Size(346, 27)
        Me.lblDeBai.TabIndex = 0
        '
        'Label2
        '
        Me.Label2.AutoSize = True
        Me.Label2.BackColor = System.Drawing.Color.Transparent
        Me.Label2.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.8!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.Label2.Location = New System.Drawing.Point(224, 163)
        Me.Label2.Name = "Label2"
        Me.Label2.Size = New System.Drawing.Size(86, 22)
        Me.Label2.TabIndex = 2
        Me.Label2.Text = "Nhập n: "
        '
        'txtN
        '
        Me.txtN.Location = New System.Drawing.Point(388, 169)
        Me.txtN.Name = "txtN"
        Me.txtN.Size = New System.Drawing.Size(124, 22)
        Me.txtN.TabIndex = 3
        '
        'btnTinh
        '
        Me.btnTinh.BackColor = System.Drawing.Color.IndianRed
        Me.btnTinh.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.btnTinh.Location = New System.Drawing.Point(228, 262)
        Me.btnTinh.Name = "btnTinh"
        Me.btnTinh.Size = New System.Drawing.Size(121, 37)
        Me.btnTinh.TabIndex = 6
        Me.btnTinh.Text = "Tính"
        Me.btnTinh.UseVisualStyleBackColor = False
        '
        'Label1
        '
        Me.Label1.AutoSize = True
        Me.Label1.BackColor = System.Drawing.Color.Transparent
        Me.Label1.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.8!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.Label1.Location = New System.Drawing.Point(228, 342)
        Me.Label1.Name = "Label1"
        Me.Label1.Size = New System.Drawing.Size(79, 22)
        Me.Label1.TabIndex = 7
        Me.Label1.Text = "Kết quả"
        '
        'lblKetQua
        '
        Me.lblKetQua.AutoSize = True
        Me.lblKetQua.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.8!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.lblKetQua.Location = New System.Drawing.Point(327, 342)
        Me.lblKetQua.Name = "lblKetQua"
        Me.lblKetQua.Size = New System.Drawing.Size(0, 22)
        Me.lblKetQua.TabIndex = 8
        '
        'txtDaySo
        '
        Me.txtDaySo.Location = New System.Drawing.Point(388, 207)
        Me.txtDaySo.Name = "txtDaySo"
        Me.txtDaySo.Size = New System.Drawing.Size(124, 22)
        Me.txtDaySo.TabIndex = 9
        '
        'lblTenBai
        '
        Me.lblTenBai.AutoSize = True
        Me.lblTenBai.BackColor = System.Drawing.Color.Transparent
        Me.lblTenBai.Font = New System.Drawing.Font("Microsoft Sans Serif", 12.0!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.lblTenBai.ForeColor = System.Drawing.Color.DarkOrange
        Me.lblTenBai.Location = New System.Drawing.Point(227, 85)
        Me.lblTenBai.Name = "lblTenBai"
        Me.lblTenBai.Size = New System.Drawing.Size(0, 25)
        Me.lblTenBai.TabIndex = 10
        '
        'Label3
        '
        Me.Label3.AutoSize = True
        Me.Label3.BackColor = System.Drawing.Color.Transparent
        Me.Label3.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.8!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.Label3.Location = New System.Drawing.Point(224, 207)
        Me.Label3.Name = "Label3"
        Me.Label3.Size = New System.Drawing.Size(128, 22)
        Me.Label3.TabIndex = 11
        Me.Label3.Text = "Nhập dãy số:"
        '
        'ImageList1
        '
        Me.ImageList1.ColorDepth = System.Windows.Forms.ColorDepth.Depth8Bit
        Me.ImageList1.ImageSize = New System.Drawing.Size(16, 16)
        Me.ImageList1.TransparentColor = System.Drawing.Color.Transparent
        '
        'ImageList2
        '
        Me.ImageList2.ColorDepth = System.Windows.Forms.ColorDepth.Depth8Bit
        Me.ImageList2.ImageSize = New System.Drawing.Size(16, 16)
        Me.ImageList2.TransparentColor = System.Drawing.Color.Transparent
        '
        'PictureBox1
        '
        Me.PictureBox1.BackColor = System.Drawing.Color.Transparent
        Me.PictureBox1.BackgroundImage = Global.TH_LTTQ5.My.Resources.Resources.rose
        Me.PictureBox1.BackgroundImageLayout = System.Windows.Forms.ImageLayout.Zoom
        Me.PictureBox1.Location = New System.Drawing.Point(112, 85)
        Me.PictureBox1.Name = "PictureBox1"
        Me.PictureBox1.Size = New System.Drawing.Size(100, 69)
        Me.PictureBox1.TabIndex = 12
        Me.PictureBox1.TabStop = False
        '
        'FrmBaiTap
        '
        Me.AutoScaleDimensions = New System.Drawing.SizeF(8.0!, 16.0!)
        Me.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font
        Me.BackgroundImage = Global.TH_LTTQ5.My.Resources.Resources.math
        Me.BackgroundImageLayout = System.Windows.Forms.ImageLayout.Stretch
        Me.ClientSize = New System.Drawing.Size(800, 450)
        Me.Controls.Add(Me.PictureBox1)
        Me.Controls.Add(Me.Label3)
        Me.Controls.Add(Me.lblTenBai)
        Me.Controls.Add(Me.txtDaySo)
        Me.Controls.Add(Me.lblKetQua)
        Me.Controls.Add(Me.Label1)
        Me.Controls.Add(Me.btnTinh)
        Me.Controls.Add(Me.txtN)
        Me.Controls.Add(Me.Label2)
        Me.Controls.Add(Me.lblDeBai)
        Me.Name = "FrmBaiTap"
        Me.Text = "FrmBaiTap"
        CType(Me.PictureBox1, System.ComponentModel.ISupportInitialize).EndInit()
        Me.ResumeLayout(False)
        Me.PerformLayout()

    End Sub

    Friend WithEvents lblDeBai As TextBox
    Friend WithEvents Label2 As Label
    Friend WithEvents txtN As TextBox
    Friend WithEvents btnTinh As Button
    Friend WithEvents Label1 As Label
    Friend WithEvents lblKetQua As Label
    Friend WithEvents txtDaySo As TextBox
    Friend WithEvents lblTenBai As Label
    Friend WithEvents Label3 As Label
    Friend WithEvents ImageList1 As ImageList
    Friend WithEvents ImageList2 As ImageList
    Friend WithEvents PictureBox1 As PictureBox
End Class
