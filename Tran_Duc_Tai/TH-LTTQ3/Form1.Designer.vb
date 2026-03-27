<Global.Microsoft.VisualBasic.CompilerServices.DesignerGenerated()> _
Partial Class Form1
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
        Me.clbLop = New System.Windows.Forms.CheckedListBox()
        Me.Label1 = New System.Windows.Forms.Label()
        Me.lstKetQua = New System.Windows.Forms.ListBox()
        Me.btnChon = New System.Windows.Forms.Button()
        Me.SuspendLayout()
        '
        'clbLop
        '
        Me.clbLop.BackColor = System.Drawing.SystemColors.ControlLightLight
        Me.clbLop.Font = New System.Drawing.Font("Microsoft Sans Serif", 9.0!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.clbLop.FormattingEnabled = True
        Me.clbLop.Location = New System.Drawing.Point(252, 81)
        Me.clbLop.Name = "clbLop"
        Me.clbLop.Size = New System.Drawing.Size(146, 346)
        Me.clbLop.TabIndex = 0
        '
        'Label1
        '
        Me.Label1.AutoSize = True
        Me.Label1.BackColor = System.Drawing.Color.Transparent
        Me.Label1.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.Label1.Location = New System.Drawing.Point(483, 84)
        Me.Label1.Name = "Label1"
        Me.Label1.Size = New System.Drawing.Size(222, 20)
        Me.Label1.TabIndex = 1
        Me.Label1.Text = "Danh sách được lựa chọn"
        '
        'lstKetQua
        '
        Me.lstKetQua.BackColor = System.Drawing.SystemColors.ControlLightLight
        Me.lstKetQua.Font = New System.Drawing.Font("Microsoft Sans Serif", 10.2!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.lstKetQua.FormattingEnabled = True
        Me.lstKetQua.ItemHeight = 20
        Me.lstKetQua.Location = New System.Drawing.Point(487, 122)
        Me.lstKetQua.Name = "lstKetQua"
        Me.lstKetQua.Size = New System.Drawing.Size(165, 204)
        Me.lstKetQua.TabIndex = 2
        '
        'btnChon
        '
        Me.btnChon.BackColor = System.Drawing.SystemColors.Info
        Me.btnChon.Font = New System.Drawing.Font("Microsoft Sans Serif", 12.0!, CType((System.Drawing.FontStyle.Bold Or System.Drawing.FontStyle.Italic), System.Drawing.FontStyle), System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.btnChon.Location = New System.Drawing.Point(487, 354)
        Me.btnChon.Name = "btnChon"
        Me.btnChon.Size = New System.Drawing.Size(220, 41)
        Me.btnChon.TabIndex = 3
        Me.btnChon.Text = "Chọn danh sách"
        Me.btnChon.UseVisualStyleBackColor = False
        '
        'Form1
        '
        Me.AutoScaleDimensions = New System.Drawing.SizeF(8.0!, 16.0!)
        Me.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font
        Me.BackgroundImage = Global.TH_LTTQ3.My.Resources.Resources.nen22
        Me.BackgroundImageLayout = System.Windows.Forms.ImageLayout.Stretch
        Me.ClientSize = New System.Drawing.Size(891, 485)
        Me.Controls.Add(Me.btnChon)
        Me.Controls.Add(Me.lstKetQua)
        Me.Controls.Add(Me.Label1)
        Me.Controls.Add(Me.clbLop)
        Me.Name = "Form1"
        Me.Text = "Form1"
        Me.ResumeLayout(False)
        Me.PerformLayout()

    End Sub

    Friend WithEvents clbLop As CheckedListBox
    Friend WithEvents Label1 As Label
    Friend WithEvents lstKetQua As ListBox
    Friend WithEvents btnChon As Button
End Class
