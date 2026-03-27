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
        Me.Label1 = New System.Windows.Forms.Label()
        Me.lstTrai = New System.Windows.Forms.ListBox()
        Me.lstPhai = New System.Windows.Forms.ListBox()
        Me.btnQuaPhai = New System.Windows.Forms.Button()
        Me.btnQuaTrai = New System.Windows.Forms.Button()
        Me.btnQuaHetPhai = New System.Windows.Forms.Button()
        Me.btnQuaHetTrai = New System.Windows.Forms.Button()
        Me.SuspendLayout()
        '
        'Label1
        '
        Me.Label1.AutoSize = True
        Me.Label1.BackColor = System.Drawing.Color.Transparent
        Me.Label1.Font = New System.Drawing.Font("Microsoft Sans Serif", 12.0!, CType((System.Drawing.FontStyle.Bold Or System.Drawing.FontStyle.Italic), System.Drawing.FontStyle), System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.Label1.Location = New System.Drawing.Point(254, 9)
        Me.Label1.Name = "Label1"
        Me.Label1.Size = New System.Drawing.Size(286, 25)
        Me.Label1.TabIndex = 0
        Me.Label1.Text = "Danh sách sinh viên lớp 17T"
        '
        'lstTrai
        '
        Me.lstTrai.BackColor = System.Drawing.SystemColors.Info
        Me.lstTrai.Font = New System.Drawing.Font("Microsoft Sans Serif", 9.0!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.lstTrai.FormattingEnabled = True
        Me.lstTrai.ItemHeight = 18
        Me.lstTrai.Location = New System.Drawing.Point(91, 103)
        Me.lstTrai.Name = "lstTrai"
        Me.lstTrai.Size = New System.Drawing.Size(201, 238)
        Me.lstTrai.TabIndex = 1
        '
        'lstPhai
        '
        Me.lstPhai.BackColor = System.Drawing.SystemColors.Info
        Me.lstPhai.Font = New System.Drawing.Font("Microsoft Sans Serif", 9.0!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.lstPhai.FormattingEnabled = True
        Me.lstPhai.ItemHeight = 18
        Me.lstPhai.Location = New System.Drawing.Point(515, 103)
        Me.lstPhai.Name = "lstPhai"
        Me.lstPhai.Size = New System.Drawing.Size(200, 238)
        Me.lstPhai.TabIndex = 2
        '
        'btnQuaPhai
        '
        Me.btnQuaPhai.BackColor = System.Drawing.SystemColors.ControlDark
        Me.btnQuaPhai.Font = New System.Drawing.Font("Microsoft Sans Serif", 9.0!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.btnQuaPhai.ForeColor = System.Drawing.SystemColors.ControlText
        Me.btnQuaPhai.Location = New System.Drawing.Point(361, 114)
        Me.btnQuaPhai.Name = "btnQuaPhai"
        Me.btnQuaPhai.Size = New System.Drawing.Size(63, 32)
        Me.btnQuaPhai.TabIndex = 3
        Me.btnQuaPhai.Text = ">"
        Me.btnQuaPhai.UseVisualStyleBackColor = False
        '
        'btnQuaTrai
        '
        Me.btnQuaTrai.BackColor = System.Drawing.Color.Transparent
        Me.btnQuaTrai.Font = New System.Drawing.Font("Microsoft Sans Serif", 9.0!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.btnQuaTrai.Location = New System.Drawing.Point(361, 152)
        Me.btnQuaTrai.Name = "btnQuaTrai"
        Me.btnQuaTrai.Size = New System.Drawing.Size(63, 32)
        Me.btnQuaTrai.TabIndex = 4
        Me.btnQuaTrai.Text = "<"
        Me.btnQuaTrai.UseVisualStyleBackColor = False
        '
        'btnQuaHetPhai
        '
        Me.btnQuaHetPhai.BackColor = System.Drawing.SystemColors.ControlDark
        Me.btnQuaHetPhai.Font = New System.Drawing.Font("Microsoft Sans Serif", 9.0!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.btnQuaHetPhai.Location = New System.Drawing.Point(361, 190)
        Me.btnQuaHetPhai.Name = "btnQuaHetPhai"
        Me.btnQuaHetPhai.Size = New System.Drawing.Size(63, 32)
        Me.btnQuaHetPhai.TabIndex = 5
        Me.btnQuaHetPhai.Text = ">>"
        Me.btnQuaHetPhai.UseVisualStyleBackColor = False
        '
        'btnQuaHetTrai
        '
        Me.btnQuaHetTrai.BackColor = System.Drawing.SystemColors.ButtonHighlight
        Me.btnQuaHetTrai.Font = New System.Drawing.Font("Microsoft Sans Serif", 9.0!, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, CType(0, Byte))
        Me.btnQuaHetTrai.Location = New System.Drawing.Point(361, 225)
        Me.btnQuaHetTrai.Name = "btnQuaHetTrai"
        Me.btnQuaHetTrai.Size = New System.Drawing.Size(63, 32)
        Me.btnQuaHetTrai.TabIndex = 6
        Me.btnQuaHetTrai.Text = "<<"
        Me.btnQuaHetTrai.UseVisualStyleBackColor = False
        '
        'Form3
        '
        Me.AutoScaleDimensions = New System.Drawing.SizeF(8.0!, 16.0!)
        Me.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font
        Me.BackgroundImage = Global.TH_LTTQ3.My.Resources.Resources.nen4
        Me.BackgroundImageLayout = System.Windows.Forms.ImageLayout.Stretch
        Me.ClientSize = New System.Drawing.Size(800, 450)
        Me.Controls.Add(Me.btnQuaHetTrai)
        Me.Controls.Add(Me.btnQuaHetPhai)
        Me.Controls.Add(Me.btnQuaTrai)
        Me.Controls.Add(Me.btnQuaPhai)
        Me.Controls.Add(Me.lstPhai)
        Me.Controls.Add(Me.lstTrai)
        Me.Controls.Add(Me.Label1)
        Me.Name = "Form3"
        Me.Text = "Form3"
        Me.ResumeLayout(False)
        Me.PerformLayout()

    End Sub

    Friend WithEvents Label1 As Label
    Friend WithEvents lstTrai As ListBox
    Friend WithEvents lstPhai As ListBox
    Friend WithEvents btnQuaPhai As Button
    Friend WithEvents btnQuaTrai As Button
    Friend WithEvents btnQuaHetPhai As Button
    Friend WithEvents btnQuaHetTrai As Button
End Class
