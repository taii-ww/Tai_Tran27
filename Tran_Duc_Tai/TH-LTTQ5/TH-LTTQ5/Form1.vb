Public Class Form1

    ' Lưu kích thước gốc của form
    Private originalSize As Size
    ' Lưu thông tin gốc của tất cả controls
    Private originalControls As New Dictionary(Of Control, ControlInfo)

    Private Structure ControlInfo
        Dim Bounds As Rectangle
        Dim FontSize As Single
    End Structure

    Private Sub SaveControlInfo(controls As Control.ControlCollection)
        For Each ctrl As Control In controls
            originalControls(ctrl) = New ControlInfo With {
                .Bounds = ctrl.Bounds,
                .FontSize = ctrl.Font.Size
            }
            ' Đệ quy cho controls lồng nhau (GroupBox, Panel,...)
            If ctrl.Controls.Count > 0 Then
                SaveControlInfo(ctrl.Controls)
            End If
        Next
    End Sub

    Private Sub Form1_Resize(sender As Object, e As EventArgs) Handles MyBase.Resize
        If originalSize.Width = 0 OrElse originalSize.Height = 0 Then Return

        ' Tính tỷ lệ scale
        Dim scaleX As Single = Me.ClientSize.Width / originalSize.Width
        Dim scaleY As Single = Me.ClientSize.Height / originalSize.Height

        ' Scale tất cả controls
        ScaleControls(Me.Controls, scaleX, scaleY)
    End Sub

    Private Sub ScaleControls(controls As Control.ControlCollection, scaleX As Single, scaleY As Single)
        For Each ctrl As Control In controls
            If originalControls.ContainsKey(ctrl) Then
                Dim info As ControlInfo = originalControls(ctrl)

                ' Scale vị trí và kích thước
                ctrl.SetBounds(
                    CInt(info.Bounds.X * scaleX),
                    CInt(info.Bounds.Y * scaleY),
                    CInt(info.Bounds.Width * scaleX),
                    CInt(info.Bounds.Height * scaleY)
                )

                ' Scale cỡ chữ
                Dim newFontSize As Single = info.FontSize * Math.Min(scaleX, scaleY)
                If newFontSize > 0 Then
                    ctrl.Font = New Font(ctrl.Font.FontFamily, newFontSize, ctrl.Font.Style)
                End If

                ' Đệ quy cho controls lồng nhau
                If ctrl.Controls.Count > 0 Then
                    ScaleControls(ctrl.Controls, scaleX, scaleY)
                End If
            End If
        Next
    End Sub



    Private Sub Form1_Load(sender As Object, e As EventArgs) Handles MyBase.Load
        Me.BackgroundImage = My.Resources.nen2
        Me.BackgroundImageLayout = ImageLayout.Stretch


        ' Lưu kích thước gốc khi form load
        originalSize = Me.ClientSize
        ' Lưu thông tin tất cả controls
        SaveControlInfo(Me.Controls)

        cboBaiTap.Items.Add("Bài 1")
        cboBaiTap.Items.Add("Bài 2")
        cboBaiTap.Items.Add("Bài 3")
        cboBaiTap.Items.Add("Bài 4")
        cboBaiTap.Items.Add("Bài 5")
        cboBaiTap.Items.Add("Bài 6")
        cboBaiTap.Items.Add("Bài 7")
        cboBaiTap.Items.Add("Bài 8")
        cboBaiTap.Items.Add("Bài 9")
        cboBaiTap.Items.Add("Bài 10")

        cboBaiTap.SelectedIndex = 0
    End Sub

    Private Sub btnThucHien_Click(sender As Object, e As EventArgs) Handles btnThucHien.Click
        If cboBaiTap.SelectedIndex = -1 Then
            MessageBox.Show("Vui lòng chọn bài!")
            Exit Sub
        End If

        Dim f As New FrmBaiTap
        f.BaiDuocChon = cboBaiTap.SelectedIndex
        f.ShowDialog()
    End Sub
End Class