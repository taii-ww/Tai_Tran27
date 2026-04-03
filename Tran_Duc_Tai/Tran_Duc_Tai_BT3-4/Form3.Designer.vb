<Global.Microsoft.VisualBasic.CompilerServices.DesignerGenerated()> _
Partial Class Form3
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
        Me.tvKhoa = New System.Windows.Forms.TreeView()
        Me.lstSinhVien = New System.Windows.Forms.ListBox()
        Me.Label1 = New System.Windows.Forms.Label()
        Me.Panel1 = New System.Windows.Forms.Panel()
        Me.Panel1.SuspendLayout()
        Me.SuspendLayout()
        '
        'tvKhoa
        '
        Me.tvKhoa.Location = New System.Drawing.Point(147, 32)
        Me.tvKhoa.Name = "tvKhoa"
        Me.tvKhoa.Size = New System.Drawing.Size(395, 450)
        Me.tvKhoa.TabIndex = 0
        '
        'lstSinhVien
        '
        Me.lstSinhVien.Dock = System.Windows.Forms.DockStyle.Bottom
        Me.lstSinhVien.FormattingEnabled = True
        Me.lstSinhVien.ItemHeight = 16
        Me.lstSinhVien.Location = New System.Drawing.Point(0, 31)
        Me.lstSinhVien.Name = "lstSinhVien"
        Me.lstSinhVien.Size = New System.Drawing.Size(128, 292)
        Me.lstSinhVien.TabIndex = 1
        '
        'Label1
        '
        Me.Label1.BackColor = System.Drawing.SystemColors.ButtonHighlight
        Me.Label1.Dock = System.Windows.Forms.DockStyle.Bottom
        Me.Label1.Font = New System.Drawing.Font("Microsoft Sans Serif", 9.0!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.Label1.Location = New System.Drawing.Point(0, 0)
        Me.Label1.Name = "Label1"
        Me.Label1.Size = New System.Drawing.Size(128, 31)
        Me.Label1.TabIndex = 2
        Me.Label1.Text = "Họ Và Tên"
        Me.Label1.TextAlign = System.Drawing.ContentAlignment.MiddleCenter
        '
        'Panel1
        '
        Me.Panel1.Controls.Add(Me.Label1)
        Me.Panel1.Controls.Add(Me.lstSinhVien)
        Me.Panel1.Location = New System.Drawing.Point(630, 159)
        Me.Panel1.Name = "Panel1"
        Me.Panel1.Size = New System.Drawing.Size(128, 323)
        Me.Panel1.TabIndex = 3
        '
        'Form3
        '
        Me.AutoScaleDimensions = New System.Drawing.SizeF(8.0!, 16.0!)
        Me.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font
        Me.BackgroundImage = Global.TH_LTTQ4.My.Resources.Resources.nenrain
        Me.BackgroundImageLayout = System.Windows.Forms.ImageLayout.Stretch
        Me.ClientSize = New System.Drawing.Size(829, 511)
        Me.Controls.Add(Me.Panel1)
        Me.Controls.Add(Me.tvKhoa)
        Me.Name = "Form3"
        Me.Text = "Form3"
        Me.Panel1.ResumeLayout(False)
        Me.ResumeLayout(False)

    End Sub

    Friend WithEvents tvKhoa As TreeView
    Friend WithEvents lstSinhVien As ListBox
    Friend WithEvents Label1 As Label
    Friend WithEvents Panel1 As Panel
End Class
