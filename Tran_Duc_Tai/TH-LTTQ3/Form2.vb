Public Class Form2
    Private Sub RadioButton2_CheckedChanged(sender As Object, e As EventArgs) Handles radTru.CheckedChanged

    End Sub

    Private Sub btnTinh_Click(sender As Object, e As EventArgs) Handles btnTinh.Click
        Dim a As Integer
        Dim b As Integer
        Dim kq As Double = 0

        If Not Integer.TryParse(txtA.Text, a) Or Not Integer.TryParse(txtB.Text, b) Then
            MessageBox.Show("Vui lòng nhập số hợp lệ!")
            Exit Sub
        End If

        If radCong.Checked Then
            kq = a + b

        ElseIf radTru.Checked Then
            kq = a - b

        ElseIf radNhan.Checked Then
            kq = a * b

        ElseIf radChia.Checked Then
            If b = 0 Then
                MessageBox.Show("Không thể chia cho 0!")
                Exit Sub
            End If
            kq = a / b   ' chia thường (ra số thực)

        ElseIf radChiaNguyen.Checked Then
            If b = 0 Then
                MessageBox.Show("Không thể chia cho 0!")
                Exit Sub
            End If
            kq = a \ b   ' chia lấy số nguyên

        ElseIf radChiaDu.Checked Then
            If b = 0 Then
                MessageBox.Show("Không thể chia cho 0!")
                Exit Sub
            End If
            kq = a Mod b   ' chia lấy dư

        ElseIf radLuyThua.Checked Then
            kq = a ^ b

        Else
            MessageBox.Show("Vui lòng chọn phép toán!")
            Exit Sub
        End If

        txtKQ.Text = kq.ToString()
    End Sub

    Private Sub Form2_Load(sender As Object, e As EventArgs) Handles MyBase.Load
        Me.BackgroundImage = My.Resources.nen3
    End Sub
End Class